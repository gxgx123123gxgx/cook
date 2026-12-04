package com.it.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.R;
import com.it.demo.dto.FoodDto;
import com.it.demo.dto.MenuDto;
import com.it.demo.entity.Food;
import com.it.demo.entity.Menu;
import com.it.demo.entity.Orders;
import com.it.demo.service.MenuService;
import com.it.demo.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu")
@Slf4j
public class MenuController {
    @Autowired
    private MenuService menuService;
    @Autowired
    private OrderService orderService;
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Menu> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Menu::getName,name);
        queryWrapper.orderByDesc(Menu::getName);
        menuService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @PostMapping("/status/{status}")
    public R<String> openStatus(@PathVariable String status, Long[] ids){
        for (Long id : ids
        ) {
            System.out.println(status);
            Menu menu = menuService.getById(id);
            menu.setStatus(status);
            menuService.updateById(menu);
        }
        return R.success("修改成功");
    }
    @DeleteMapping
    private R<String> delete(Long[] ids){
        for (Long id : ids
        ) {
            LambdaQueryWrapper<Orders> lambdaQueryWrapper=new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(Orders::getMenuid,id);
            Orders orders=orderService.getOne(lambdaQueryWrapper);
            if(orders==null){
                menuService.removeById(id);
            }else {
                return R.error("已被使用 无法删除");
            }
        }
        return R.success("删除成功");
    }
    /*
     * 传过来的是json数据 需要使用@RequestBody来获取
     * */
    @PostMapping
    public R<String> save(@RequestBody MenuDto menuDto){
        System.out.println(menuDto);
        menuService.savaWithFood(menuDto);
        return R.success("增加成功");
    }
    @GetMapping("/{id}")
    public R<FoodDto> get(@PathVariable Long id){
        System.out.println(id);
        System.out.println("---------------------------------------");
        FoodDto foodDto=menuService.getByIdWithFood(id);
        return R.success(foodDto);
    }
    @PutMapping
    public R<String> update(@RequestBody MenuDto menuDto){
        menuService.updateWithFood(menuDto);
        return R.success("修改成功");
    }
}
