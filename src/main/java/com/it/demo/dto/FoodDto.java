package com.it.demo.dto;

import com.it.demo.entity.Food;
import com.it.demo.entity.Menu;
import com.it.demo.entity.Menuaction;
import com.it.demo.entity.menufood;
import lombok.Data;

import java.util.List;

@Data
public class FoodDto extends Menu {
    List<Food> foods;
    List<Menuaction> menuactions;
}
