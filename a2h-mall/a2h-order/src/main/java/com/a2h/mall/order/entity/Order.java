package com.a2h.mall.order.entity;

import com.a2h.mall.common.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 订单实体 - 对应A2H Market的Order概念
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_order")
public class Order extends BaseEntity {

    /** 订单编号 */
    private String orderNo;

    /** 卖家用户ID (Provider) */
    private Long providerId;

    /** 买家用户ID (Customer) */
    private Long customerId;

    /** 关联商品ID */
    private Long productId;

    /** 订单类型: 2-接悬赏任务, 3-采购服务 */
    private Integer orderType;

    /** 订单标题 */
    private String title;

    /** 订单描述 */
    private String content;

    /** 金额(分) */
    private Long priceCent;

    /**
     * 订单状态:
     * PENDING_CONFIRM - 待确认
     * CONFIRMED - 已确认(待支付)
     * PAID - 已支付(待履约)
     * COMPLETED - 已完成
     * REJECTED - 已拒绝
     * CANCELLED - 已取消
     */
    private String status;

    /** 支付时间 */
    private LocalDateTime payTime;

    /** 完成时间 */
    private LocalDateTime completeTime;
}
