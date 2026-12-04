package com.it.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.entity.Sug;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface SugMapper extends BaseMapper<Sug> {
    @Delete("delete * from sug where id = #{id}")
    void realdeletebyid(@Param("id") Long id);
    @Update("update sug set is_delete='1' where id=#{id}")
    void logiDelete(@Param("id") Long id);
}
