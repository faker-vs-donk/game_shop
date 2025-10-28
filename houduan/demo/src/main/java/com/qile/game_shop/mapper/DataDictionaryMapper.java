package com.qile.game_shop.mapper;

import com.qile.game_shop.domain.DataDictionary;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Entity com.qile.game_shop.domain.DataDictionary
 */
@Mapper
public interface DataDictionaryMapper {

    int deleteByPrimaryKey(Long id);

    int insert(DataDictionary record);

    int insertSelective(DataDictionary record);

    DataDictionary selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(DataDictionary record);

    int updateByPrimaryKey(DataDictionary record);

}
