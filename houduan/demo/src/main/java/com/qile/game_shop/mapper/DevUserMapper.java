package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.DevUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Entity com.qile.game_shop.domain.DevUser
 */
@Mapper
public interface DevUserMapper {

    int deleteByPrimaryKey(Long id);

    int insert(DevUser record);

    int insertSelective(DevUser record);

    DevUser selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(DevUser record);

    int updateByPrimaryKey(DevUser record);

    DevUser selectByUserName(String password);
}
