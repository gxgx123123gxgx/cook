package com.it.demo.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.common.BaseContext;
import com.it.demo.entity.Menu;
import com.it.demo.entity.Orders;
import com.it.demo.entity.Urecord;
import com.it.demo.entity.User;
import com.it.demo.mapper.OrderMapper;
import com.it.demo.service.MenuService;
import com.it.demo.service.OrderService;
import com.it.demo.service.UrecordService;
import com.it.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Orders> implements OrderService{
    @Autowired
    private MenuService menuService;
    @Autowired
    private UserService userService;
    @Autowired
    private UrecordService urecordService;
    @Override
    public void addOrder(Long id) {
        Orders order=new Orders();
        Snowflake snowflake = IdUtil.createSnowflake(12, 13);
        order.setId(snowflake.nextId());
        LambdaQueryWrapper<Menu> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Menu::getId,id);
        User user=userService.getById(BaseContext.getCurrentuId());
        Menu menu=menuService.getOne(lambdaQueryWrapper);
        Urecord urecord=new Urecord();
        urecord.setId(snowflake.nextId());
        urecord.setMenuname(menu.getName());
        urecord.setUsername(user.getUsername());
        urecord.setAction("添加此食谱到自己的所选订单");
        urecordService.save(urecord);
        int count=0;
        count++;
        menu.setCount(count);
        menuService.updateById(menu);
        order.setMenuid(id);
        Long uid= BaseContext.getCurrentuId();
        order.setUserid(uid);
        System.out.println(order);
        this.save(order);
    }
}
