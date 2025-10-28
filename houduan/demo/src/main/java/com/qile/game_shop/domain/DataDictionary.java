package com.qile.game_shop.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName data_dictionary
 */
@Data
public class DataDictionary implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 类型编码
     */
    private String typecode;

    /**
     * 类型名称
     */
    private String typename;

    /**
     * 类型值ID
     */
    private Long valueid;

    /**
     * 类型值Name
     */
    private String valuename;

    /**
     * 创建者（来源于backend_user用户表的用户id）
     */
    private Long createdby;

    /**
     * 创建时间
     */
    private Date creationdate;

    /**
     * 更新者（来源于backend_user用户表的用户id）
     */
    private Long modifyby;

    /**
     * 最新更新时间
     */
    private Date modifydate;

    /**
     * 
     */
    private String typeflag;

    private static final long serialVersionUID = 1L;
}