package com.qile.game_shop.service;

import com.qile.game_shop.domain.AppVersion;
import com.qile.game_shop.mapper.AppVersionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppVersionService {
    @Autowired
    AppVersionMapper appVersionMapper;
    public void save(AppVersion appVersion) {
        appVersionMapper.insert(appVersion);

    }
}
