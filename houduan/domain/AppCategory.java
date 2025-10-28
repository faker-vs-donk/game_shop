package com.qile.game_shop.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 游戏分类表
 * @TableName app_category
 */
@Data
public class AppCategory implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 分类编码
     */
    private String categorycode;

    /**
     * 分类名称
     */
    private String categoryname;

    /**
     * 父级分类ID
     */
    private Long parentid;

    /**
     * 创建者
     */
    private Long createdby;

    /**
     * 创建时间
     */
    private Date creationtime;

    /**
     * 更新者
     */
    private Long modifyby;

    /**
     * 更新时间
     */
    private Date modifydate;

    private static final long serialVersionUID = 1L;
}