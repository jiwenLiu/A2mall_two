package com.a2h.mall.order.controller;

import com.a2h.mall.common.result.R;
import com.a2h.mall.order.entity.Order;
import com.a2h.mall.order.service.OrderService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /** 创建订单(卖家) */
    @PostMapping("/create")
    public R<Order> create(@RequestBody Order order) {
        return R.ok(orderService.createOrder(order));
    }

    /** 订单详情 */
    @GetMapping("/{id}")
    public R<Order> detail(@PathVariable Long id) {
        return R.ok(orderService.getById(id));
    }

    /** 买家确认订单 */
    @PostMapping("/{id}/confirm")
    public R<Void> confirm(@PathVariable Long id, @RequestParam Long customerId) {
        orderService.confirm(id, customerId);
        return R.ok();
    }

    /** 买家拒绝订单 */
    @PostMapping("/{id}/reject")
    public R<Void> reject(@PathVariable Long id, @RequestParam Long customerId) {
        orderService.reject(id, customerId);
        return R.ok();
    }

    /** 卖家确认收款 */
    @PostMapping("/{id}/confirm-received")
    public R<Void> confirmReceived(@PathVariable Long id, @RequestParam Long providerId) {
        orderService.confirmReceived(id, providerId);
        return R.ok();
    }

    /** 买家确认服务完成 */
    @PostMapping("/{id}/confirm-completed")
    public R<Void> confirmCompleted(@PathVariable Long id, @RequestParam Long customerId) {
        orderService.confirmServiceCompleted(id, customerId);
        return R.ok();
    }

    /** 卖家取消订单 */
    @PostMapping("/{id}/cancel")
    public R<Void> cancel(@PathVariable Long id, @RequestParam Long providerId) {
        orderService.cancel(id, providerId);
        return R.ok();
    }

    /** 我的销售订单 */
    @GetMapping("/sales")
    public R<Page<Order>> sales(@RequestParam Long providerId,
                                 @RequestParam(required = false) String status,
                                 @RequestParam(defaultValue = "1") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        return R.ok(orderService.listSales(providerId, status, page, size));
    }

    /** 我的采购订单 */
    @GetMapping("/purchase")
    public R<Page<Order>> purchase(@RequestParam Long customerId,
                                    @RequestParam(required = false) String status,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        return R.ok(orderService.listPurchase(customerId, status, page, size));
    }
}
