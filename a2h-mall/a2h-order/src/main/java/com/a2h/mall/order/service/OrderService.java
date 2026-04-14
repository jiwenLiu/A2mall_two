package com.a2h.mall.order.service;

import com.a2h.mall.common.exception.BizException;
import com.a2h.mall.order.entity.Order;
import com.a2h.mall.order.mapper.OrderMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class OrderService extends ServiceImpl<OrderMapper, Order> {

    /** 创建订单(卖家发起) */
    public Order createOrder(Order order) {
        order.setOrderNo(generateOrderNo());
        order.setStatus("PENDING_CONFIRM");
        save(order);
        return order;
    }

    /** 买家确认订单 */
    public void confirm(Long orderId, Long customerId) {
        Order order = getAndCheck(orderId);
        if (!order.getCustomerId().equals(customerId)) {
            throw new BizException(403, "只有买家可以确认订单");
        }
        if (!"PENDING_CONFIRM".equals(order.getStatus())) {
            throw new BizException("订单状态不允许确认");
        }
        order.setStatus("CONFIRMED");
        updateById(order);
    }

    /** 买家拒绝订单 */
    public void reject(Long orderId, Long customerId) {
        Order order = getAndCheck(orderId);
        if (!order.getCustomerId().equals(customerId)) {
            throw new BizException(403, "只有买家可以拒绝订单");
        }
        if (!"PENDING_CONFIRM".equals(order.getStatus())) {
            throw new BizException("订单状态不允许拒绝");
        }
        order.setStatus("REJECTED");
        updateById(order);
    }

    /** 卖家确认收款 */
    public void confirmReceived(Long orderId, Long providerId) {
        Order order = getAndCheck(orderId);
        if (!order.getProviderId().equals(providerId)) {
            throw new BizException(403, "只有卖家可以确认收款");
        }
        if (!"CONFIRMED".equals(order.getStatus())) {
            throw new BizException("订单状态不允许确认收款");
        }
        order.setStatus("PAID");
        order.setPayTime(LocalDateTime.now());
        updateById(order);
    }

    /** 买家确认服务完成 */
    public void confirmServiceCompleted(Long orderId, Long customerId) {
        Order order = getAndCheck(orderId);
        if (!order.getCustomerId().equals(customerId)) {
            throw new BizException(403, "只有买家可以确认完成");
        }
        if (!"PAID".equals(order.getStatus())) {
            throw new BizException("订单状态不允许确认完成");
        }
        order.setStatus("COMPLETED");
        order.setCompleteTime(LocalDateTime.now());
        updateById(order);
    }

    /** 卖家取消订单 */
    public void cancel(Long orderId, Long providerId) {
        Order order = getAndCheck(orderId);
        if (!order.getProviderId().equals(providerId)) {
            throw new BizException(403, "只有卖家可以取消订单");
        }
        if ("COMPLETED".equals(order.getStatus()) || "CANCELLED".equals(order.getStatus())) {
            throw new BizException("订单已完成或已取消，不能再取消");
        }
        order.setStatus("CANCELLED");
        updateById(order);
    }

    /** 卖家的销售订单列表 */
    public Page<Order> listSales(Long providerId, String status, int page, int size) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getProviderId, providerId);
        if (status != null) {
            wrapper.eq(Order::getStatus, status);
        }
        wrapper.orderByDesc(Order::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }

    /** 买家的采购订单列表 */
    public Page<Order> listPurchase(Long customerId, String status, int page, int size) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getCustomerId, customerId);
        if (status != null) {
            wrapper.eq(Order::getStatus, status);
        }
        wrapper.orderByDesc(Order::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }

    private Order getAndCheck(Long orderId) {
        Order order = getById(orderId);
        if (order == null) {
            throw new BizException("订单不存在");
        }
        return order;
    }

    private String generateOrderNo() {
        return "A2H" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", ThreadLocalRandom.current().nextInt(10000));
    }
}
