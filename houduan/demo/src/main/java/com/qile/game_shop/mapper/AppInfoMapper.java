package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.AppInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Entity com.qile.game_shop.domain.AppInfo
 */
@Mapper
public interface AppInfoMapper {

    int deleteByPrimaryKey(Long id);

    int insert(AppInfo record);

    int insertSelective(AppInfo record);

    AppInfo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(AppInfo record);

    int updateByPrimaryKey(AppInfo record);

    List<AppInfo> selectBy(AppInfo appInfo);
}
