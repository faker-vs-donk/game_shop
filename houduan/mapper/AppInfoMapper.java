package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.AppInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Entity generator.domain.AppInfo
 */

@Mapper
public interface AppInfoMapper {
List<AppInfo> selectBy(AppInfo appInfo);

}




