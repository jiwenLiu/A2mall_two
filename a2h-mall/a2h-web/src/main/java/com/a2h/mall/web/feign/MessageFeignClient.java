package com.a2h.mall.web.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "a2h-message")
public interface MessageFeignClient {

    @PostMapping("/api/message/send")
    Map<String, Object> send(@RequestBody Map<String, Object> message);

    @GetMapping("/api/message/inbox")
    Map<String, Object> inbox(@RequestParam Long userId,
                               @RequestParam(defaultValue = "1") int page,
                               @RequestParam(defaultValue = "20") int size);

    @GetMapping("/api/message/history")
    Map<String, Object> history(@RequestParam Long userId,
                                 @RequestParam Long peerId,
                                 @RequestParam(defaultValue = "1") int page,
                                 @RequestParam(defaultValue = "20") int size);

    @PostMapping("/api/message/{id}/ack")
    Map<String, Object> ack(@PathVariable("id") Long id);

    @GetMapping("/api/message/unread-count")
    Map<String, Object> unreadCount(@RequestParam Long userId);
}
