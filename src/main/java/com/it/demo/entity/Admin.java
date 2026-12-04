package com.it.demo.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Admin implements Serializable {
    private Long id;
    private String password;
    private String name;
}
