package com.it.demo.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.it.demo.common.BaseContext;
import com.it.demo.dto.FoodDto;
import com.it.demo.dto.MenuDto;
import com.it.demo.entity.*;
import com.it.demo.mapper.MenuMapper;
import com.it.demo.mapper.Menu_FoodMapper;
import com.it.demo.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {
    @Autowired
    private Menu_FoodService menu_foodService;
    @Autowired
    private MenuService menuService;
    @Resource
    Menu_FoodMapper menu_foodmapper;
    @Autowired
    private UserService userService;
    @Autowired
    private FoodService foodService;
    @Autowired
    private UrecordService urecordService;
    @Autowired
    private MenuactionService menuactionService;
    Snowflake snowflake = IdUtil.createSnowflake(12, 13);
    @Transactional
    public void savaWithFood(MenuDto menuDto){
        menuDto.setId(snowflake.nextId());
        this.save(menuDto);
        int[] id=menuDto.getFood_id();
        for (int i = 0; i <id.length ; i++) {
            menufood menu=new menufood();
            menu.setFoodid(id[i]);
            menu.setMenuid(menuDto.getId());
            menu.setCreateTime(LocalDateTime.now());
            menu.setUpdateTime(LocalDateTime.now());
            menu.setIsDeleted(0);
            System.out.println(menu);
            menu_foodService.save(menu);
            System.out.println(menu);
    }
        String inf=menuDto.getInformation();
        inf = inf.trim();
        String[] action = inf.split("\\s+");
        Menuaction menuaction=new Menuaction();
        for (int j = 0; j <action.length ; j++) {
            menuaction.setAction(action[j]);
            menuaction.setId(snowflake.nextId());
            menuaction.setMenuid(menuDto.getId());
            menuactionService.save(menuaction);
        }
    }
    public FoodDto getByIdWithFood(Long id){
        System.out.println("---------------------------------------");
        Menu menu=menuService.getById(id);
        System.out.println("---------------------------------------");
        System.out.println(menu);
        FoodDto foodDto=new FoodDto();
        BeanUtils.copyProperties(menu,foodDto);
        List<menufood> menufoods=new ArrayList<>();
        LambdaQueryWrapper<menufood> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(menufood::getMenuid,id);
        menufoods=menu_foodService.list(lambdaQueryWrapper);
        List<Menuaction> menuactions=new ArrayList<>();
        LambdaQueryWrapper<Menuaction> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(Menuaction::getMenuid,id);
        menuactions=menuactionService.list(queryWrapper);
        System.out.println("////////////////");
        System.out.println(menufoods);
        System.out.println(menuactions);
        foodDto.setMenuactions(menuactions);
        List<Food> foods=new ArrayList<>();
        LambdaQueryWrapper<Food> lambdaQueryWrapper1=new LambdaQueryWrapper<>();
        for (int i = 0; i <menufoods.size() ; i++) {
            int ids=menufoods.get(i).getFoodid();
            Food food=new Food();
            food=foodService.getById(ids);
            foods.add(food);
        }
        foodDto.setFoods(foods);
        if (BaseContext.getCurrentuId()!=null){
            Snowflake snowflake = IdUtil.createSnowflake(12, 13);
            User user=userService.getById(BaseContext.getCurrentuId());
            Urecord urecord=new Urecord();
            urecord.setId(snowflake.nextId());
            urecord.setMenuname(menu.getName());
            urecord.setUsername(user.getUsername());
            urecord.setAction("使用了"+menu.getName());
            urecordService.save(urecord);
        }
        return  foodDto;
    }

    @Override
    public void updateWithFood(MenuDto menuDto) {
        this.updateById(menuDto);
        LambdaQueryWrapper<menufood> queryWrapper=new LambdaQueryWrapper<>();
        LambdaQueryWrapper<Menuaction> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(menufood::getMenuid,menuDto.getId());
        lambdaQueryWrapper.eq(Menuaction::getMenuid,menuDto.getId());
        menu_foodService.remove(queryWrapper);
        menuactionService.remove(lambdaQueryWrapper);
        int b=menuDto.getFood_id().length;
        for (int i = 0; i < menuDto.getFood_id().length; i++) {
            menufood menu_food=new menufood();
            Snowflake snowflake = IdUtil.createSnowflake(12, 13);
            menu_food.setId(snowflake.nextId());
            menu_food.setMenuid(menuDto.getId());
            menu_food.setFoodid(menuDto.getFood_id()[i]);
            menu_foodService.save(menu_food);
            b=b-1;
        }
        String inf=menuDto.getInformation();
        inf = inf.trim();
        String[] action = inf.split("\\s+");
        Menuaction menuaction=new Menuaction();
        for (int j = 0; j <action.length ; j++) {
            menuaction.setAction(action[j]);
            menuaction.setId(snowflake.nextId());
            menuaction.setMenuid(menuDto.getId());
            menuactionService.save(menuaction);
        }
    }

}
