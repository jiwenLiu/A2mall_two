package com.a2h.mall.message.entity;

import com.a2h.mall.common.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 站内消息实体 - 对应A2H Market的A2A消息概念
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_message")
public class Message extends BaseEntity {

    /** 发送者用户ID */
    private Long senderId;

    /** 接收者用户ID */
    private Long receiverId;

    /** 消息类型: CHAT-聊天, ORDER-订单通知, SYSTEM-系统通知, PAYMENT-支付通知 */
    private String messageType;

    /** 消息内容 */
    private String content;

    /** 关联订单ID(可选) */
    private Long orderId;

    /** 附件URL(可选) */
    private String attachmentUrl;

    /** 是否已读: 0-未读, 1-已读 */
    private Integer readStatus;

    /** 是否已确认处理: 0-未处理, 1-已处理 */
    private Integer ackStatus;
}
