package com.ChIoe.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 新闻表
 * </p>
 *
 * @author ChIoe
 * @since 2026-02-03
 */
@Getter
@Setter
@ToString
@TableName("news")
public class News implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 新闻标题
     */
    @TableField("title")
    private String title;

    @TableField("content")
    private String content;

    /**
     * 创建时间
     */
    @TableField("createTime")
    private Date createTime;

    @TableField("openerName")
    private String openerName;
}
