package com.it.demo.dto;

import com.it.demo.entity.Menu;
import com.it.demo.entity.menufood;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class MenuDto extends Menu {
    private List<menufood> menu_foods=new ArrayList<>();
    private int[] food_id;
}
