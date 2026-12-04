package com.it.demo.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Menu implements Serializable {
    private Long id;

    //名称
    private String name;

    private  int count;

    //菜品详情
    private String information;

    //图片
    private String image;
    //ar图片
    private String arimage;


    //0 停用 1 起用
        private String status;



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
