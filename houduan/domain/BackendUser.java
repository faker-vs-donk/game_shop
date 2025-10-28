package com.qile.game_shop.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 后台管理员表
 * @TableName backend_user
 */
@Data
public class BackendUser implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 用户账号
     */
    private String usercode;

    /**
     * 用户名称
     */
    private String username;

    /**
     * 用户类型
     */
    private Long usertype;

    /**
     * 用户密码
     */
    private String userpassword;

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