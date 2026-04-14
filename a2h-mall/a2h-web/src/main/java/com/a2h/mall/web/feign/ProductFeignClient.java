package com.a2h.mall.web.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "a2h-product")
public interface ProductFeignClient {

    @GetMapping("/api/product/search")
    Map<String, Object> search(@RequestParam(required = false) String keyword,
                                @RequestParam(required = false) Integer type,
                                @RequestParam(required = false) String location,
                                @RequestParam(defaultValue = "1") int page,
                                @RequestParam(defaultValue = "10") int size);

    @GetMapping("/api/product/{id}")
    Map<String, Object> detail(@PathVariable("id") Long id);

    @PostMapping("/api/product/publish")
    Map<String, Object> publish(@RequestBody Map<String, Object> product);

    @GetMapping("/api/product/my")
    Map<String, Object> myProducts(@RequestParam Long userId,
                                    @RequestParam(required = false) Integer type,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size);
}
