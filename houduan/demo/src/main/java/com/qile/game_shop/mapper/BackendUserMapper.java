package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.BackendUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Entity com.qile.game_shop.domain.BackendUser
 */

@Mapper
public interface BackendUserMapper {

    int deleteByPrimaryKey(Long id);

    int insert(BackendUser record);

    int insertSelective(BackendUser record);

    BackendUser selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(BackendUser record);

    int updateByPrimaryKey(BackendUser record);

    BackendUser selectByUserName(String username);
}
