package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.AppVersion;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Entity com.qile.game_shop.domain.AppVersion
 */
@Mapper
public interface AppVersionMapper {

    int deleteByPrimaryKey(Long id);

    int insert(AppVersion record);

    int insertSelective(AppVersion record);

    AppVersion selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(AppVersion record);

    int updateByPrimaryKey(AppVersion record);

    List<AppVersion> selectByAppId(Long appid);
}
