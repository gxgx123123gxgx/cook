package com.it.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.it.demo.entity.Orders;


public interface OrderService extends IService<Orders> {
    void addOrder(Long id);
}
