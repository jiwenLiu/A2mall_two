package com.a2h.mall.web.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "a2h-order")
public interface OrderFeignClient {

    @PostMapping("/api/order/create")
    Map<String, Object> create(@RequestBody Map<String, Object> order);

    @GetMapping("/api/order/{id}")
    Map<String, Object> detail(@PathVariable("id") Long id);

    @PostMapping("/api/order/{id}/confirm")
    Map<String, Object> confirm(@PathVariable("id") Long id, @RequestParam Long customerId);

    @PostMapping("/api/order/{id}/reject")
    Map<String, Object> reject(@PathVariable("id") Long id, @RequestParam Long customerId);

    @PostMapping("/api/order/{id}/confirm-received")
    Map<String, Object> confirmReceived(@PathVariable("id") Long id, @RequestParam Long providerId);

    @PostMapping("/api/order/{id}/confirm-completed")
    Map<String, Object> confirmCompleted(@PathVariable("id") Long id, @RequestParam Long customerId);

    @PostMapping("/api/order/{id}/cancel")
    Map<String, Object> cancel(@PathVariable("id") Long id, @RequestParam Long providerId);

    @GetMapping("/api/order/sales")
    Map<String, Object> sales(@RequestParam Long providerId,
                               @RequestParam(required = false) String status,
                               @RequestParam(defaultValue = "1") int page,
                               @RequestParam(defaultValue = "10") int size);

    @GetMapping("/api/order/purchase")
    Map<String, Object> purchase(@RequestParam Long customerId,
                                  @RequestParam(required = false) String status,
                                  @RequestParam(defaultValue = "1") int page,
                                  @RequestParam(defaultValue = "10") int size);
}
