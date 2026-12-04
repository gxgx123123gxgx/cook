package com.it.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.entity.menufood;
import com.it.demo.mapper.Menu_FoodMapper;
import com.it.demo.service.Menu_FoodService;
import org.springframework.stereotype.Service;

@Service
public class Menu_FoodServiceImpl extends ServiceImpl<Menu_FoodMapper, menufood> implements Menu_FoodService {
}
