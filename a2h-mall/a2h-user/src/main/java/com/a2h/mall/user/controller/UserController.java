package com.a2h.mall.user.controller;

import com.a2h.mall.common.result.R;
import com.a2h.mall.user.entity.User;
import com.a2h.mall.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /** 注册 */
    @PostMapping("/register")
    public R<User> register(@RequestBody Map<String, String> params) {
        User user = userService.register(
                params.get("username"),
                params.get("password"),
                params.get("nickname"),
                params.get("phone")
        );
        user.setPassword(null);
        return R.ok(user);
    }

    /** 登录 */
    @PostMapping("/login")
    public R<Map<String, String>> login(@RequestBody Map<String, String> params) {
        String token = userService.login(params.get("username"), params.get("password"));
        return R.ok(Map.of("token", token));
    }

    /** 获取当前用户信息 */
    @GetMapping("/info")
    public R<User> info(@RequestHeader("Authorization") String token) {
        User user = userService.getUserByToken(token);
        if (user == null) {
            return R.fail(401, "未登录或登录已过期");
        }
        user.setPassword(null);
        return R.ok(user);
    }

    /** 登出 */
    @PostMapping("/logout")
    public R<Void> logout(@RequestHeader("Authorization") String token) {
        userService.logout(token);
        return R.ok();
    }

    /** 更新个人资料 */
    @PutMapping("/profile")
    public R<Void> updateProfile(@RequestHeader("Authorization") String token,
                                  @RequestBody User updateUser) {
        User user = userService.getUserByToken(token);
        if (user == null) {
            return R.fail(401, "未登录");
        }
        updateUser.setId(user.getId());
        updateUser.setPassword(null); // 不允许通过此接口改密码
        userService.updateById(updateUser);
        return R.ok();
    }
}
