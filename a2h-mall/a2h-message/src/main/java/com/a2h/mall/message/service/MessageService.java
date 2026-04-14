package com.a2h.mall.message.service;

import com.a2h.mall.message.entity.Message;
import com.a2h.mall.message.mapper.MessageMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageService extends ServiceImpl<MessageMapper, Message> {

    /** 发送消息 */
    public Message send(Message message) {
        message.setReadStatus(0);
        message.setAckStatus(0);
        save(message);
        return message;
    }

    /** 获取收件箱(未读消息) */
    public Page<Message> inbox(Long userId, int page, int size) {
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Message::getReceiverId, userId)
               .eq(Message::getAckStatus, 0)
               .orderByDesc(Message::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }

    /** 聊天历史 */
    public Page<Message> history(Long userId, Long peerId, int page, int size) {
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(w -> w
                .and(inner -> inner.eq(Message::getSenderId, userId).eq(Message::getReceiverId, peerId))
                .or(inner -> inner.eq(Message::getSenderId, peerId).eq(Message::getReceiverId, userId))
        );
        wrapper.orderByDesc(Message::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }

    /** 标记已读 */
    public void markRead(Long messageId) {
        Message msg = getById(messageId);
        if (msg != null) {
            msg.setReadStatus(1);
            updateById(msg);
        }
    }

    /** 确认处理 */
    public void ack(Long messageId) {
        Message msg = getById(messageId);
        if (msg != null) {
            msg.setAckStatus(1);
            msg.setReadStatus(1);
            updateById(msg);
        }
    }

    /** 未读消息数 */
    public long unreadCount(Long userId) {
        return count(new LambdaQueryWrapper<Message>()
                .eq(Message::getReceiverId, userId)
                .eq(Message::getReadStatus, 0));
    }
}
