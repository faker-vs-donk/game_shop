package com.qile.game_shop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qile.game_shop.domain.AppInfo;
import com.qile.game_shop.mapper.AppInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppInfoService {
    @Autowired
    AppInfoMapper appInfoMapper;
    public PageInfo getPage(AppInfo appInfo, Integer pageNum) {

        PageHelper.startPage(pageNum,5,"id desc");

    List<AppInfo> list=appInfoMapper.selectBy(appInfo);

    if(pageNum<=0){
        throw new RuntimeException("当前页不能小于等于0");
    }

     return new PageInfo(list);
    }
}
