package com.a2h.mall.web.controller;

import com.a2h.mall.web.feign.ProductFeignClient;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * 首页控制器
 */
@Controller
@RequiredArgsConstructor
public class IndexController {

    private final ProductFeignClient productFeignClient;

    @GetMapping("/")
    public String index(@RequestParam(required = false) String keyword,
                        @RequestParam(required = false) Integer type,
                        @RequestParam(required = false) String location,
                        @RequestParam(defaultValue = "1") int page,
                        Model model, HttpSession session) {
        Map<String, Object> result = productFeignClient.search(keyword, type, location, page, 12);
        model.addAttribute("result", result);
        model.addAttribute("keyword", keyword);
        model.addAttribute("type", type);
        model.addAttribute("location", location);
        model.addAttribute("currentPage", page);
        model.addAttribute("user", session.getAttribute("user"));
        return "index";
    }
}
