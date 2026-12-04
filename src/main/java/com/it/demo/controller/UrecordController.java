package com.it.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.BaseContext;
import com.it.demo.common.R;
import com.it.demo.entity.Menu;
import com.it.demo.entity.Orders;
import com.it.demo.entity.Urecord;

import com.it.demo.entity.User;
import com.it.demo.mapper.UrecordMapper;
import com.it.demo.service.UrecordService;
import com.it.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/record")
@Slf4j
public class UrecordController {
    @Autowired
    UrecordService urecordService;
    @Autowired
    UserService userService;

    UrecordMapper urecordMapper;
    @GetMapping("/adminpage")
    public R<Page> adminpage(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Urecord> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Urecord::getMenuname,name);
        queryWrapper.orderByDesc(Urecord::getCreateTime);
        urecordService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<Urecord> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),Urecord::getMenuname,name).eq(Urecord::getIsDeleted,1);
        User user=userService.getById(BaseContext.getCurrentuId());
        queryWrapper.eq(Urecord::getUsername,user.getUsername());
        queryWrapper.orderByDesc(Urecord::getCreateTime);
        urecordService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    @DeleteMapping
    private R<String> delete(Long id){
            LambdaQueryWrapper<Urecord> lambdaQueryWrapper=new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(Urecord::getId,id);
            Urecord urecord=urecordService.getOne(lambdaQueryWrapper);
            if(BaseContext.getCurrentuId() ==null){
               urecordService.removeById(id);
            }else {
                urecord.setIsDeleted(0);
                urecordService.updateById(urecord);

            }

        return R.success("修改成功");
    }

}
