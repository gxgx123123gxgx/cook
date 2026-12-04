package com.it.demo;

import com.it.demo.entity.User;
import com.it.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {
    @Autowired
    UserService userService;
    @Test
    void contextLoads() {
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
