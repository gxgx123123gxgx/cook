package com.it.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.entity.Urecord;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UrecordMapper extends BaseMapper<Urecord> {
    @Delete("delete * from urecord where id = #{id}")
    void realdeletebyid(@Param("id") Long id);
    @Update("UPDATE urecord SET is_deleted=1 WHERE id= #{id} AND is_deleted=0")
    void logiDelete(@Param("id") Long id);
}
