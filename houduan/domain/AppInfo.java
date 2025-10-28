package com.qile.game_shop.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 游戏信息表
 * @TableName app_info
 */
@Data
public class AppInfo implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 软件名称
     */
    private String softwarename;

    /**
     * APK名称
     */
    private String apkname;

    /**
     * 支持ROM
     */
    private String supportrom;

    /**
     * 界面语言
     */
    private String interfacelanguage;

    /**
     * 软件大小(MB)
     */
    private BigDecimal softwaresize;

    /**
     * 更新日期
     */
    private Date updatedate;

    /**
     * 开发者ID
     */
    private Long devid;

    /**
     * 应用信息
     */
    private String appinfo;

    /**
     * 状态(1待审核 2审核通过 3审核不通过 4已上架 5已下架)
     */
    private Long status;

    /**
     * logo地址
     */
    private String logopicpath;

    /**
     * 上架时间
     */
    private Date onsaledate;

    /**
     * 下架时间
     */
    private Date offsaledate;

    /**
     * 平台ID
     */
    private Long flatformid;

    /**
     * 三级分类ID
     */
    private Long categorylevel3;

    /**
     * 下载量
     */
    private Long downloads;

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