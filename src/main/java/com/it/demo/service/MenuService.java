package com.it.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.it.demo.dto.FoodDto;
import com.it.demo.dto.MenuDto;
import com.it.demo.entity.Menu;

public interface MenuService extends IService<Menu> {
    void savaWithFood(MenuDto menuDto);

    FoodDto getByIdWithFood(Long id);

    void updateWithFood(MenuDto menuDto);
}
