package com.a2h.mall.web.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "a2h-user")
public interface UserFeignClient {

    @PostMapping("/api/user/login")
    Map<String, Object> login(@RequestBody Map<String, String> params);

    @PostMapping("/api/user/register")
    Map<String, Object> register(@RequestBody Map<String, String> params);

    @GetMapping("/api/user/info")
    Map<String, Object> info(@RequestHeader("Authorization") String token);

    @PostMapping("/api/user/logout")
    Map<String, Object> logout(@RequestHeader("Authorization") String token);
}
