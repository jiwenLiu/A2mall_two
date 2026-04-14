package com.a2h.mall.message.controller;

import com.a2h.mall.common.result.R;
import com.a2h.mall.message.entity.Message;
import com.a2h.mall.message.service.MessageService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/message")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    /** 发送消息 */
    @PostMapping("/send")
    public R<Message> send(@RequestBody Message message) {
        return R.ok(messageService.send(message));
    }

    /** 收件箱 */
    @GetMapping("/inbox")
    public R<Page<Message>> inbox(@RequestParam Long userId,
                                   @RequestParam(defaultValue = "1") int page,
                                   @RequestParam(defaultValue = "20") int size) {
        return R.ok(messageService.inbox(userId, page, size));
    }

    /** 聊天历史 */
    @GetMapping("/history")
    public R<Page<Message>> history(@RequestParam Long userId,
                                     @RequestParam Long peerId,
                                     @RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "20") int size) {
        return R.ok(messageService.history(userId, peerId, page, size));
    }

    /** 确认消息 */
    @PostMapping("/{id}/ack")
    public R<Void> ack(@PathVariable Long id) {
        messageService.ack(id);
        return R.ok();
    }

    /** 未读数 */
    @GetMapping("/unread-count")
    public R<Map<String, Long>> unreadCount(@RequestParam Long userId) {
        return R.ok(Map.of("unread", messageService.unreadCount(userId)));
    }
}
