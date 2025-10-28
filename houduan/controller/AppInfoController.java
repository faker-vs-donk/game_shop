package com.qile.game_shop.controller;

import com.github.pagehelper.PageInfo;
import com.qile.game_shop.domain.AppInfo;
import com.qile.game_shop.service.AppInfoService;
import com.qile.game_shop.vo.ResultVo;
import com.sun.xml.internal.bind.v2.schemagen.xmlschema.Appinfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appInfo")
public class AppInfoController {

    @Autowired
    AppInfoService appInfoService;

    @PostMapping("/page")
    public ResultVo page(@ModelAttribute AppInfo appInfo, @RequestParam(defaultValue = "1") Integer pageNum){
        //数据 List total pages
        PageInfo pageInfo= appInfoService.getPage(appInfo,pageNum);



        return ResultVo.success("",pageInfo);

    }
}
