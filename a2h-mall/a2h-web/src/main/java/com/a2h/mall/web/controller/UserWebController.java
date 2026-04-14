package com.a2h.mall.web.controller;

import com.a2h.mall.web.feign.MessageFeignClient;
import com.a2h.mall.web.feign.ProductFeignClient;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * 用户中心页面控制器
 */
@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserWebController {

    private final ProductFeignClient productFeignClient;
    private final MessageFeignClient messageFeignClient;

    /** 个人中心 */
    @GetMapping("/center")
    public String center(HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        return "user/center";
    }

    /** 我的商品/服务 */
    @GetMapping("/my-products")
    public String myProducts(@RequestParam(required = false) Integer type,
                             @RequestParam(defaultValue = "1") int page,
                             HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> result = productFeignClient.myProducts(
                Long.valueOf(user.get("id").toString()), type, page, 10);
        model.addAttribute("result", result);
        model.addAttribute("user", user);
        return "user/my-products";
    }

    /** 我的消息 */
    @GetMapping("/messages")
    public String messages(@RequestParam(defaultValue = "1") int page,
                           HttpSession session, Model model) {
        Map<String, Object> user = getUser(session);
        if (user == null) return "redirect:/login";

        Map<String, Object> result = messageFeignClient.inbox(
                Long.valueOf(user.get("id").toString()), page, 20);
        model.addAttribute("result", result);
        model.addAttribute("user", user);
        return "user/messages";
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> getUser(HttpSession session) {
        return (Map<String, Object>) session.getAttribute("user");
    }
}
