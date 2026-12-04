package com.it.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.entity.Sug;
import com.it.demo.mapper.SugMapper;
import com.it.demo.service.SugService;
import org.springframework.stereotype.Service;

@Service
public class SugServiceImpl extends ServiceImpl<SugMapper,Sug> implements SugService {
}
