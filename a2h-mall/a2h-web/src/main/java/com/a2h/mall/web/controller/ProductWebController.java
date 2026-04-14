package com.a2h.mall.web.controller;

import com.a2h.mall.web.feign.ProductFeignClient;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 商品页面控制器
 */
@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductWebController {

    private final ProductFeignClient productFeignClient;

    /** 商品详情页 */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, HttpSession session) {
        Map<String, Object> result = productFeignClient.detail(id);
        model.addAttribute("product", result.get("data"));
        model.addAttribute("user", session.getAttribute("user"));
        return "product/detail";
    }

    /** 发布商品页 */
    @GetMapping("/publish")
    public String publishPage(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", session.getAttribute("user"));
        return "product/publish";
    }

    /** 提交发布 */
    @PostMapping("/publish")
    public String doPublish(@RequestParam String title,
                            @RequestParam String content,
                            @RequestParam Integer type,
                            @RequestParam(required = false) String priceDesc,
                            @RequestParam(required = false) String serviceMethod,
                            @RequestParam(required = false) String serviceLocation,
                            HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        @SuppressWarnings("unchecked")
        Map<String, Object> user = (Map<String, Object>) session.getAttribute("user");

        Map<String, Object> product = new HashMap<>();
        product.put("userId", user.get("id"));
        product.put("title", title);
        product.put("content", content);
        product.put("type", type);
        product.put("priceDesc", priceDesc);
        product.put("serviceMethod", serviceMethod);
        product.put("serviceLocation", serviceLocation);

        try {
            Map<String, Object> result = productFeignClient.publish(product);
            if (Boolean.TRUE.equals(result.get("ok"))) {
                return "redirect:/user/my-products";
            }
            model.addAttribute("error", result.get("message"));
        } catch (Exception e) {
            model.addAttribute("error", "发布失败: " + e.getMessage());
        }
        model.addAttribute("user", session.getAttribute("user"));
        return "product/publish";
    }
}
