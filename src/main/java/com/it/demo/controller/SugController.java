package com.it.demo.controller;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.BaseContext;
import com.it.demo.common.R;
import com.it.demo.dto.FoodDto;
import com.it.demo.dto.MenuDto;
import com.it.demo.entity.*;
import com.it.demo.mapper.SugMapper;
import com.it.demo.service.SugService;
import com.it.demo.service.UserService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sug")
public class SugController {
    Snowflake snowflake = IdUtil.createSnowflake(12, 13);
    @Autowired
    SugService sugService;
    @Autowired
    UserService userService;
    SugMapper sugMapper;
    @GetMapping("/adminpage")
    public R<Page> adminpage(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Sug> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Sug::getInformation,name);
        queryWrapper.orderByDesc(Sug::getCreateTime);
        sugService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Sug> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Sug::getInformation,name).eq(Sug::getIsDelete,1);
        User user=userService.getById(BaseContext.getCurrentuId());
        queryWrapper.eq(Sug::getName,user.getName());
        queryWrapper.orderByDesc(Sug::getCreateTime);
        sugService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @DeleteMapping
    private R<String> delete(Long[] ids){
        for (Long id : ids)
        {
            LambdaQueryWrapper<Sug> lambdaQueryWrapper=new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(Sug::getId,id);
            Sug sug=new Sug();
            sug=sugService.getOne(lambdaQueryWrapper);
            if(BaseContext.getCurrentuId() ==null){
                sugService.removeById(id);
            }else {
                sug.setIsDelete(0);
                sugService.updateById(sug);
            }
        }
        return R.success("删除成功");
    }
    @PostMapping
    public R<String> save(@RequestBody Sug sug){
        User user=userService.getById(BaseContext.getCurrentuId());
        sug.setName(user.getName());
        sug.setId(snowflake.nextId());
        sug.setStatus("0");
        sug.setRequest("未回复");
        sugService.save(sug);
        return R.success("增加成功");
    }
    @GetMapping("/{id}")
    public R<Sug> get(@PathVariable Long id){
        System.out.println(id);
        System.out.println("---------------------------------------");
        Sug sug=sugService.getById(id);
        return R.success(sug);
    }
    @PutMapping
    public R<String> update(@RequestBody Sug sug){
        sugService.updateById(sug);
        return R.success("修改成功");
    }

}
