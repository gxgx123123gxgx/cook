package com.it.demo.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.it.demo.common.BaseContext;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Menuaction {

    private Long id;
    private Long menuid;
    private String action;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;


}
