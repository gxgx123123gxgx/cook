package com.it.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;

@Data
public class User implements Serializable {


    private Long id;

    //账号
    private String name;

    //手机号
    private String telephone;

    //姓名
    private String username;
    //密码
    private String password;
    //状态 0:禁用，1:正常
    private Integer status;
}
