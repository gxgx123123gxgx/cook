package com.it.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.entity.Urecord;
import com.it.demo.mapper.UrecordMapper;
import com.it.demo.service.UrecordService;
import org.springframework.stereotype.Service;

@Service
public class UrecordServiceImpl extends ServiceImpl<UrecordMapper, Urecord> implements UrecordService {
}
