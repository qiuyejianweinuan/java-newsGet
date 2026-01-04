package com.yxy.newsget.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName news
 */
@TableName(value ="news")
@Data
public class News implements Serializable {
    /**
     * 
     */
    @TableId
    private Long id;

    /**
     * 
     */
    private String content;

    /**
     * 
     */
    private Date newsTime;

    /**
     * 
     */
    private String title;

    /**
     * 
     */
    private String moduleId;

    /**
     * 
     */
    private String url;

    /**
     * 
     */
    private String type;

    /**
     * 
     */
    private String author;

    /**
     * 
     */
    private String avatar;

    /**
     * 
     */
    private String cover;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}