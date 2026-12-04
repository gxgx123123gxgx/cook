package com.it.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.entity.Admin;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AdminMapper extends BaseMapper<Admin> {
}
