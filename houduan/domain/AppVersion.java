package com.qile.game_shop.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 游戏版本表
 * @TableName app_version
 */
@Data
public class AppVersion implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 应用ID
     */
    private Long appid;

    /**
     * 版本号
     */
    private String versionno;

    /**
     * 版本信息
     */
    private String versioninfo;

    /**
     * 发布状态(1待发布 2已发布 3已下线)
     */
    private Long publishstatus;

    /**
     * 下载链接
     */
    private String downloadlink;

    /**
     * 版本大小(MB)
     */
    private BigDecimal versionsize;

    /**
     * 创建者
     */
    private Long createdby;

    /**
     * 创建时间
     */
    private Date creationdate;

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