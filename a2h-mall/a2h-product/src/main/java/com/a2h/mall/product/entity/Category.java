package com.a2h.mall.product.entity;

import com.a2h.mall.common.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商品分类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_category")
public class Category extends BaseEntity {

    /** 分类名称 */
    private String name;

    /** 父分类ID, 0为顶级 */
    private Long parentId;

    /** 图标URL */
    private String iconUrl;

    /** 排序 */
    private Integer sortOrder;

    /** 状态: 0-禁用, 1-启用 */
    private Integer status;
}
