package com.qile.game_shop.mapper;
import java.util.List;

import com.qile.game_shop.domain.AppCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity generator.domain.AppCategory
 */
@Mapper
public interface AppCategoryMapper {
    AppCategory selectById(Long id);
}




