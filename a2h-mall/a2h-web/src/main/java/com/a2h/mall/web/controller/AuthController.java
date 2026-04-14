package com.a2h.mall.web.controller;

import com.a2h.mall.web.feign.UserFeignClient;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * 登录注册控制器
 */
@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserFeignClient userFeignClient;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session, Model model) {
        try {
            Map<String, Object> result = userFeignClient.login(Map.of("username", username, "password", password));
            if (Boolean.TRUE.equals(result.get("ok"))) {
                @SuppressWarnings("unchecked")
                Map<String, String> data = (Map<String, String>) result.get("data");
                String token = data.get("token");
                session.setAttribute("token", token);

                Map<String, Object> userResult = userFeignClient.info(token);
                session.setAttribute("user", userResult.get("data"));
                return "redirect:/";
            }
            model.addAttribute("error", result.get("message"));
        } catch (Exception e) {
            model.addAttribute("error", "登录失败: " + e.getMessage());
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String nickname,
                             @RequestParam String phone,
                             Model model) {
        try {
            Map<String, Object> result = userFeignClient.register(
                    Map.of("username", username, "password", password, "nickname", nickname, "phone", phone));
            if (Boolean.TRUE.equals(result.get("ok"))) {
                return "redirect:/login";
            }
            model.addAttribute("error", result.get("message"));
        } catch (Exception e) {
            model.addAttribute("error", "注册失败: " + e.getMessage());
        }
        return "register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token != null) {
            try {
                userFeignClient.logout(token);
            } catch (Exception ignored) {
            }
        }
        session.invalidate();
        return "redirect:/";
    }
}
