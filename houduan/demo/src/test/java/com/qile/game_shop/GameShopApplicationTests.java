package com.qile.game_shop;

import com.qile.game_shop.domain.AppCategory;
import com.qile.game_shop.mapper.AppCategoryMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GameShopApplicationTests {

    @Autowired
    AppCategoryMapper appCategoryMapper;

    @Test
    void contextLoads() {
        AppCategory appCategories = (AppCategory) appCategoryMapper.selectByPrimaryKey(2L);
        System.out.println(appCategories);
    }

}
