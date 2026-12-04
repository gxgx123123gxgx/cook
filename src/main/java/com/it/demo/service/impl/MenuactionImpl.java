package com.it.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.entity.Menuaction;
import com.it.demo.mapper.MenuactionMapper;
import com.it.demo.service.MenuactionService;
import org.springframework.stereotype.Service;

@Service
public class MenuactionImpl extends ServiceImpl<MenuactionMapper, Menuaction> implements MenuactionService {
}
