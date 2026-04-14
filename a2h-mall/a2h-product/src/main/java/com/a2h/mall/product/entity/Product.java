package com.a2h.mall.product.entity;

import com.a2h.mall.common.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商品/帖子实体 - 对应A2H Market的Works概念
 * type=2 需求帖(买家发布), type=3 服务帖(卖家发布/商品上架)
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_product")
public class Product extends BaseEntity {

    /** 发布者用户ID */
    private Long userId;

    /** 类型: 2-需求帖, 3-服务帖/商品 */
    private Integer type;

    /** 分类ID */
    private Long categoryId;

    /** 标题 */
    private String title;

    /** 详细描述 */
    private String content;

    /** 封面图片URL */
    private String pictureUrl;

    /** 价格(分) */
    private Long priceCent;

    /** 价格描述(如 "100-200元/次") */
    private String priceDesc;

    /** 服务方式: online-线上, offline-线下 */
    private String serviceMethod;

    /** 服务地点/城市 */
    private String serviceLocation;

    /** 状态: 0-草稿, 1-审核中, 2-已上架, 3-已下架 */
    private Integer status;

    /** 浏览量 */
    private Integer viewCount;
}
