package com.it.demo.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Food implements Serializable {

    private int id;

    //名称
    private String name;

    //图片
    private String image;


    //0 停用 1 起用
    private String status;

    //0 蔬菜 1 肉蛋 2海鲜
    private Integer sort;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;



    //是否删除
    /**
     * 0删除1正常
     */
    @TableLogic(value = "0",delval = "1")
    private Integer isDeleted;
}
