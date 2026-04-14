package com.a2h.mall.web.controller;

import com.a2h.mall.web.feign.OrderFeignClient;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 订单页面控制器
 */
@Controller
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderWebController {

    private final OrderFeignClient orderFeignClient;

    /** 我的销售订单 */
    @GetMapping("/sales")
    public String sales(@RequestParam(required = false) String status,
                        @RequestParam(defaultValue = "1") int page,
                        HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> result = orderFeignClient.sales(
                Long.valueOf(user.get("id").toString()), status, page, 10);
        model.addAttribute("result", result);
        model.addAttribute("user", user);
        model.addAttribute("activeTab", "sales");
        return "order/list";
    }

    /** 我的采购订单 */
    @GetMapping("/purchase")
    public String purchase(@RequestParam(required = false) String status,
                           @RequestParam(defaultValue = "1") int page,
                           HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> result = orderFeignClient.purchase(
                Long.valueOf(user.get("id").toString()), status, page, 10);
        model.addAttribute("result", result);
        model.addAttribute("user", user);
        model.addAttribute("activeTab", "purchase");
        return "order/list";
    }

    /** 订单详情 */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> result = orderFeignClient.detail(id);
        model.addAttribute("order", result.get("data"));
        model.addAttribute("user", user);
        return "order/detail";
    }

    /** 创建订单(卖家) */
    @PostMapping("/create")
    public String create(@RequestParam Long customerId,
                         @RequestParam Long productId,
                         @RequestParam Integer orderType,
                         @RequestParam String title,
                         @RequestParam String content,
                         @RequestParam Long priceCent,
                         HttpSession session) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> order = new HashMap<>();
        order.put("providerId", user.get("id"));
        order.put("customerId", customerId);
        order.put("productId", productId);
        order.put("orderType", orderType);
        order.put("title", title);
        order.put("content", content);
        order.put("priceCent", priceCent);

        orderFeignClient.create(order);
        return "redirect:/order/sales";
    }

    /** 订单操作(确认/拒绝/取消等) */
    @PostMapping("/{id}/action")
    public String action(@PathVariable Long id,
                         @RequestParam String actionType,
                         HttpSession session) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";
        Long userId = Long.valueOf(user.get("id").toString());

        switch (actionType) {
            case "confirm" -> orderFeignClient.confirm(id, userId);
            case "reject" -> orderFeignClient.reject(id, userId);
            case "confirmReceived" -> orderFeignClient.confirmReceived(id, userId);
            case "confirmCompleted" -> orderFeignClient.confirmCompleted(id, userId);
            case "cancel" -> orderFeignClient.cancel(id, userId);
        }
        return "redirect:/order/" + id;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> getUser(HttpSession session) {
        return (Map<String, Object>) session.getAttribute("user");
    }
}
