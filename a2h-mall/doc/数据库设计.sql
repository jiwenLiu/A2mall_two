-- ============================================================
-- A2H Mall O2O电商平台 - 数据库初始化脚本
-- 数据库: MySQL 8.0+
-- 字符集: utf8mb4
-- ============================================================

CREATE DATABASE IF NOT EXISTS `a2h_mall` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `a2h_mall`;

-- -----------------------------------------------------------
-- 1. 用户表
-- -----------------------------------------------------------
CREATE TABLE `t_user` (
    `id`                  BIGINT       NOT NULL COMMENT '主键ID',
    `username`            VARCHAR(50)  NOT NULL COMMENT '用户名(登录账号)',
    `password`            VARCHAR(64)  NOT NULL COMMENT '密码(MD5加密)',
    `nickname`            VARCHAR(50)  NOT NULL COMMENT '昵称',
    `phone`               VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    `email`               VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `avatar_url`          VARCHAR(500) DEFAULT NULL COMMENT '头像URL',
    `payment_qrcode_url`  VARCHAR(500) DEFAULT NULL COMMENT '收款码URL',
    `role`                VARCHAR(20)  NOT NULL DEFAULT 'BOTH' COMMENT '角色: PROVIDER-卖家, CUSTOMER-买家, BOTH-双重',
    `realname_status`     TINYINT      NOT NULL DEFAULT 0 COMMENT '实名认证: 0-未认证, 1-认证中, 2-已认证',
    `status`              TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用, 1-正常',
    `deleted`             TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-正常, 1-已删除',
    `create_time`         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- -----------------------------------------------------------
-- 2. 商品分类表
-- -----------------------------------------------------------
CREATE TABLE `t_category` (
    `id`          BIGINT       NOT NULL COMMENT '主键ID',
    `name`        VARCHAR(50)  NOT NULL COMMENT '分类名称',
    `parent_id`   BIGINT       NOT NULL DEFAULT 0 COMMENT '父分类ID, 0为顶级',
    `icon_url`    VARCHAR(500) DEFAULT NULL COMMENT '图标URL',
    `sort_order`  INT          NOT NULL DEFAULT 0 COMMENT '排序(越小越靠前)',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `deleted`     TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类表';

-- -----------------------------------------------------------
-- 3. 商品/帖子表 (对应A2H Market的Works)
-- -----------------------------------------------------------
CREATE TABLE `t_product` (
    `id`                BIGINT        NOT NULL COMMENT '主键ID',
    `user_id`           BIGINT        NOT NULL COMMENT '发布者用户ID',
    `type`              TINYINT       NOT NULL COMMENT '类型: 2-需求帖, 3-服务帖/商品',
    `category_id`       BIGINT        DEFAULT NULL COMMENT '分类ID',
    `title`             VARCHAR(100)  NOT NULL COMMENT '标题',
    `content`           TEXT          NOT NULL COMMENT '详细描述',
    `picture_url`       VARCHAR(500)  DEFAULT NULL COMMENT '封面图片URL',
    `price_cent`        BIGINT        DEFAULT NULL COMMENT '价格(分)',
    `price_desc`        VARCHAR(100)  DEFAULT NULL COMMENT '价格描述',
    `service_method`    VARCHAR(20)   DEFAULT NULL COMMENT '服务方式: online-线上, offline-线下',
    `service_location`  VARCHAR(100)  DEFAULT NULL COMMENT '服务地点/城市',
    `status`            TINYINT       NOT NULL DEFAULT 0 COMMENT '状态: 0-草稿, 1-审核中, 2-已上架, 3-已下架',
    `view_count`        INT           NOT NULL DEFAULT 0 COMMENT '浏览量',
    `deleted`           TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    `create_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_type_status` (`type`, `status`),
    KEY `idx_category_id` (`category_id`),
    FULLTEXT KEY `ft_title_content` (`title`, `content`) WITH PARSER ngram
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品/帖子表';

-- -----------------------------------------------------------
-- 4. 订单表
-- -----------------------------------------------------------
CREATE TABLE `t_order` (
    `id`            BIGINT       NOT NULL COMMENT '主键ID',
    `order_no`      VARCHAR(30)  NOT NULL COMMENT '订单编号',
    `provider_id`   BIGINT       NOT NULL COMMENT '卖家用户ID',
    `customer_id`   BIGINT       NOT NULL COMMENT '买家用户ID',
    `product_id`    BIGINT       NOT NULL COMMENT '关联商品ID',
    `order_type`    TINYINT      NOT NULL COMMENT '订单类型: 2-接悬赏任务, 3-采购服务',
    `title`         VARCHAR(100) NOT NULL COMMENT '订单标题',
    `content`       TEXT         DEFAULT NULL COMMENT '订单描述',
    `price_cent`    BIGINT       NOT NULL COMMENT '金额(分)',
    `status`        VARCHAR(20)  NOT NULL DEFAULT 'PENDING_CONFIRM' COMMENT '状态: PENDING_CONFIRM/CONFIRMED/PAID/COMPLETED/REJECTED/CANCELLED',
    `pay_time`      DATETIME     DEFAULT NULL COMMENT '支付时间',
    `complete_time` DATETIME     DEFAULT NULL COMMENT '完成时间',
    `deleted`       TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_provider_id` (`provider_id`),
    KEY `idx_customer_id` (`customer_id`),
    KEY `idx_product_id` (`product_id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单表';

-- -----------------------------------------------------------
-- 5. 消息表
-- -----------------------------------------------------------
CREATE TABLE `t_message` (
    `id`             BIGINT       NOT NULL COMMENT '主键ID',
    `sender_id`      BIGINT       NOT NULL COMMENT '发送者用户ID',
    `receiver_id`    BIGINT       NOT NULL COMMENT '接收者用户ID',
    `message_type`   VARCHAR(20)  NOT NULL DEFAULT 'CHAT' COMMENT '消息类型: CHAT/ORDER/SYSTEM/PAYMENT',
    `content`        TEXT         NOT NULL COMMENT '消息内容',
    `order_id`       BIGINT       DEFAULT NULL COMMENT '关联订单ID',
    `attachment_url`  VARCHAR(500) DEFAULT NULL COMMENT '附件URL',
    `read_status`    TINYINT      NOT NULL DEFAULT 0 COMMENT '已读: 0-未读, 1-已读',
    `ack_status`     TINYINT      NOT NULL DEFAULT 0 COMMENT '已处理: 0-未处理, 1-已处理',
    `deleted`        TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    `create_time`    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_receiver_id` (`receiver_id`, `read_status`),
    KEY `idx_sender_receiver` (`sender_id`, `receiver_id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消息表';

-- -----------------------------------------------------------
-- 初始分类数据
-- -----------------------------------------------------------
INSERT INTO `t_category` (`id`, `name`, `parent_id`, `sort_order`, `status`) VALUES
(1, '技术服务', 0, 1, 1),
(2, '设计创意', 0, 2, 1),
(3, '教育培训', 0, 3, 1),
(4, '生活服务', 0, 4, 1),
(5, '商务服务', 0, 5, 1),
(101, '软件开发', 1, 1, 1),
(102, 'AI/数据', 1, 2, 1),
(103, '运维部署', 1, 3, 1),
(201, 'UI设计', 2, 1, 1),
(202, '平面设计', 2, 2, 1),
(203, '视频制作', 2, 3, 1),
(301, '编程教学', 3, 1, 1),
(302, '语言培训', 3, 2, 1),
(401, '家政保洁', 4, 1, 1),
(402, '维修安装', 4, 2, 1),
(501, '法律咨询', 5, 1, 1),
(502, '财务代账', 5, 2, 1);
