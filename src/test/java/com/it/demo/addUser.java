package com.it.demo;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.entity.User;
import com.it.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
@RestController
public class addUser {
    @Autowired
    UserService userService;
    @Test
    void addTest(){
        User user=new User();
        user.setId((long) 123456);
        user.setPassword("123456");
        user.setName("wwsw");
        user.setUsername("我无所谓");
        user.setStatus(0);
        user.setTelephone("15654556654");
        userService.save(user);
    }
}
