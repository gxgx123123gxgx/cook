package com.it.demo.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.entity.menufood;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface Menu_FoodMapper extends BaseMapper<menufood> {
    @Select("select * from menufood where menu_id = #{menu_id}")
    List<menufood> SelectbyId(@Param("menu_id") Long menu_id);

}
