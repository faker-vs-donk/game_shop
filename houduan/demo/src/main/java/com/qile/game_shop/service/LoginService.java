package com.qile.game_shop.service;

import com.qile.game_shop.domain.BackendUser;
import com.qile.game_shop.domain.DevUser;
import com.qile.game_shop.dto.LoginDto;
import com.qile.game_shop.mapper.BackendUserMapper;
import com.qile.game_shop.mapper.DevUserMapper;
import com.qile.game_shop.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    @Autowired
    BackendUserMapper backendUserMapper;
    @Autowired
    DevUserMapper devUserMapper;

    public String login(LoginDto loginDto) {
        //判断账号密码是否正确
        if (loginDto.getUserType().equals("admin")) {
            BackendUser admin = backendUserMapper.selectByUserName(loginDto.getUsername());
            if (admin == null) {
                throw new RuntimeException("该账号不存在");
            }

            if (!admin.getUserpassword().equals(loginDto.getPassword())) {
                throw new RuntimeException("密码错误");
            }
            //账号密码都正确的话，那我们就要给人家token令牌

            String token = JwtUtils.getToken(loginDto.getUsername());
            return token;

        } else if (loginDto.getUserType().equals("dev")) {
            DevUser devUser = devUserMapper.selectByUserName(loginDto.getUsername());
            if (devUser == null) {
                throw new RuntimeException("该账号不存在");
            }

            if (!devUser.getDevpassword().equals(loginDto.getPassword())) {
                throw new RuntimeException("密码错误");
            }

            String token = JwtUtils.getToken(loginDto.getUsername());
            return token;

        } else {
            throw new RuntimeException("非法操作");
        }
    }
}
