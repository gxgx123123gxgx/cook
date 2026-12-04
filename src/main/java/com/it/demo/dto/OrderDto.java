package com.it.demo.dto;


import com.it.demo.entity.Menu;
import com.it.demo.entity.Orders;
import com.it.demo.entity.User;
import lombok.Data;

import java.util.List;
@Data
public class OrderDto extends Orders {
    private String username;
    private  String phone;
    private String name;
}
