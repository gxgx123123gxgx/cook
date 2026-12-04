package com.it.demo.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

@Data
public class Urecord {
    private Long id;

    private String username;

    private String menuname;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    //是否删除
    /**
     * 0删除1正常
     */

    private Integer isDeleted;
    private String action;
}
