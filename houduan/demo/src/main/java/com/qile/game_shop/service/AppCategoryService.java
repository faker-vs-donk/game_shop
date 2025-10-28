package com.qile.game_shop.service;

import com.qile.game_shop.domain.AppCategory;
import com.qile.game_shop.mapper.AppCategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppCategoryService {

    @Autowired
    AppCategoryMapper appCategoryMapper;

    public AppCategory getTree(){

        //查询所有分类
        List<AppCategory> list=appCategoryMapper.selectAll();
        //最终组装成一个大树
        AppCategory tree =new AppCategory();
        for(AppCategory appCategory :list){
            //找到入口
            if(appCategory.getParentid()==null){
            //找孩子
              tree =  findChildren(appCategory,list);
            }
        }
        return tree ;
    }

    private AppCategory findChildren(AppCategory appCategory, List<AppCategory> list) {
    //递归算法找孩子节点  先给这个appCategory下面的孩子节点占个位置
        appCategory.setChildren(new ArrayList<>());
        for(AppCategory category:list){
            if(category.getParentid()==appCategory.getId()){
                //说明是app Category的下一级孩子
                appCategory.getChildren().add(category);
                //继续找孩子的孩子
                findChildren(category,list);
            }
        }
        return appCategory;
    }
}
