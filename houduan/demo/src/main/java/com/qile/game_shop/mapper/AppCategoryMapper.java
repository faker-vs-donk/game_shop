package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.AppCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Entity com.qile.game_shop.domain.AppCategory
 */
@Mapper
public interface AppCategoryMapper {

    int deleteByPrimaryKey(Long id);

    int insert(AppCategory record);

    int insertSelective(AppCategory record);

    AppCategory selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(AppCategory record);

    int updateByPrimaryKey(AppCategory record);

    List<AppCategory> selectAll();
}
