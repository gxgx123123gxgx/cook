package com.it.demo.controller;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import cn.hutool.db.sql.Order;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.BaseContext;
import com.it.demo.common.R;
import com.it.demo.dto.MenuDto;
import com.it.demo.dto.OrderDto;
import com.it.demo.entity.*;
import com.it.demo.service.MenuService;
import com.it.demo.service.OrderService;
import com.it.demo.service.UrecordService;
import com.it.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Slf4j
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private MenuService menuService;
    @Autowired
    private UserService userService;

    @PutMapping
    private R<String> addOrder(Long id){
        LambdaQueryWrapper<Orders> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Orders::getMenuid,id).eq(Orders::getUserid,BaseContext.getCurrentuId());
        Orders orders=orderService.getOne(lambdaQueryWrapper);
        Menu menu=new Menu();
        menu=menuService.getById(id);
        if (menu.getStatus().equals("0"))
        {
            return R.error("食谱已停用");
        }
        if (orders==null){
            orderService.addOrder(id);
            return R.success("添加成功");
        }
        return R.error("已有食谱，请勿重复添加");
    }
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        //构造分页构造器
        Page<Orders> pageInfo =new Page<>(page,pageSize);
        Page<OrderDto> page1=new Page<>();
        LambdaQueryWrapper<Menu> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        Long id =null;
       if (name!=null) {
            lambdaQueryWrapper.like(Menu::getName, name);
            Menu menu =menuService.getOne(lambdaQueryWrapper);
            id = menu.getId();
        }
        //构造查询构造器
        LambdaQueryWrapper<Orders> queryWrapper=new LambdaQueryWrapper<>();
        //查询条件
        queryWrapper.like(id!=null,Orders::getMenuid,id);
        //排序
        queryWrapper.orderByAsc(Orders::getUpdateTime);

        List<Orders> orders=orderService.list(queryWrapper);
        orderService.page(pageInfo,queryWrapper);

        BeanUtils.copyProperties(pageInfo,page1,"records");
        List<Orders> records=pageInfo.getRecords();
        List<OrderDto> list=records.stream().map((item)->{
            OrderDto orderDto=new OrderDto();
            BeanUtils.copyProperties(item,orderDto);
            Long  Uid=item.getUserid();
            Long menuid=item.getMenuid();
            User user=userService.getById(Uid);
            Menu menu=menuService.getById(menuid);
            if (user!=null){
                String username=user.getName();
                String phone=user.getTelephone();
                System.out.println(username);
                orderDto.setUsername(username);
                orderDto.setPhone(phone);
            }
            if (menu!=null){
                String menuname=menu.getName();
                orderDto.setName(menuname);
            }
            return orderDto;
        }).collect(Collectors.toList());
        page1.setRecords(list);
        return R.success(page1);
    }
    @GetMapping("/userpage")
    public R<Page> userpage(int page, int pageSize, String name){
        //构造分页构造器
        Page<Orders> pageInfo =new Page<>(page,pageSize);
        Page<OrderDto> page1=new Page<>();
        LambdaQueryWrapper<Menu> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        Long id =null;
        if (name!=null) {
            lambdaQueryWrapper.like(Menu::getName, name);
            Menu menu =menuService.getOne(lambdaQueryWrapper);
            id = menu.getId();
        }
        //构造查询构造器
        LambdaQueryWrapper<Orders> queryWrapper=new LambdaQueryWrapper<>();
        //查询条件
        queryWrapper.like(id!=null,Orders::getMenuid,id);
        Long uid= BaseContext.getCurrentuId();
        queryWrapper.like(uid!=null,Orders::getUserid,uid);
        //排序
        queryWrapper.orderByAsc(Orders::getUpdateTime);
        List<Orders> orders=orderService.list(queryWrapper);
        orderService.page(pageInfo,queryWrapper);
        BeanUtils.copyProperties(pageInfo,page1,"records");
        List<Orders> records=pageInfo.getRecords();
        List<OrderDto> list=records.stream().map((item)->{
            OrderDto orderDto=new OrderDto();
            BeanUtils.copyProperties(item,orderDto);
            Long  Uid=item.getUserid();
            Long menuid=item.getMenuid();
            User user=userService.getById(Uid);
            Menu menu=menuService.getById(menuid);
            if (user!=null){
                String username=user.getName();
                String phone=user.getTelephone();
                System.out.println(username);
                orderDto.setUsername(username);
                orderDto.setPhone(phone);
            }
            if (menu!=null){
                String menuname=menu.getName();
                orderDto.setName(menuname);
            }
            return orderDto;
        }).collect(Collectors.toList());
        page1.setRecords(list);
        return R.success(page1);
    }
    @DeleteMapping
    private R<String> delete(Long id){
        Orders orders=orderService.getById(id);
        Long menuid=orders.getMenuid();
        LambdaQueryWrapper<Menu> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Menu::getId,menuid);
        Menu menu=menuService.getOne(lambdaQueryWrapper);
        int count=menu.getCount();
        count--;
        menu.setCount(count);
        menuService.updateById(menu);
        orderService.removeById(id);
        return R.success("删除成功");
    }

}
