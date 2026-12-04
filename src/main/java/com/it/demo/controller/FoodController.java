package com.it.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.R;
import com.it.demo.entity.Food;
import com.it.demo.entity.User;
import com.it.demo.service.FoodService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
@Slf4j
public class FoodController {
    @Autowired
    private FoodService foodService;
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Food> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Food::getName,name);
        queryWrapper.orderByDesc(Food::getName);
        foodService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @PostMapping("/status/{status}")
    public R<String> openStatus(@PathVariable String status, Long[] ids){
        for (Long id : ids
        ) {
            Food food = foodService.getById(id);
            food.setStatus(status);
            foodService.updateById(food);
        }
        return R.success("修改成功");
    }
    @DeleteMapping
    private R<String> delete(Long[] ids){
        for (Long id : ids
        ) {
            foodService.removeById(id);
        }
        return R.success("修改成功");
    }
    /*
     * 传过来的是json数据 需要使用@RequestBody来获取
     * */
    @PostMapping
    public R<String> save(@RequestBody Food food){
        foodService.save(food);
        return R.success("新增食物·成功");
    }
    @GetMapping("/{id}")
    public R<Food> get(@PathVariable Long id){
        Food food=foodService.getById(id);
        return R.success(food);
    }
    @PutMapping
    public R<String> update(@RequestBody Food food){
        int id=food.getId();
        log.info("id");
        foodService.updateById(food);
        return R.success("修改成功");
    }
    @GetMapping("/list")
    public R<List<Food>> List(Food food){
        log.info("list success");
        LambdaQueryWrapper<Food> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(food.getSort()!=null,Food::getSort,food.getSort());
        lambdaQueryWrapper.orderByAsc(Food::getSort).orderByAsc(Food::getUpdateTime);
        List<Food> list=foodService.list(lambdaQueryWrapper);
        return R.success(list);
    }
}
