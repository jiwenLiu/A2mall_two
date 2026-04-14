package com.a2h.mall.user.service;

import com.a2h.mall.common.exception.BizException;
import com.a2h.mall.user.entity.User;
import com.a2h.mall.user.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class UserService extends ServiceImpl<UserMapper, User> {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String TOKEN_PREFIX = "user:token:";
    private static final long TOKEN_EXPIRE_HOURS = 24;

    /** 用户注册 */
    public User register(String username, String password, String nickname, String phone) {
        // 检查用户名是否已存在
        long count = count(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (count > 0) {
            throw new BizException("用户名已存在");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8)));
        user.setNickname(nickname);
        user.setPhone(phone);
        user.setRole("BOTH");
        user.setRealnameStatus(0);
        user.setStatus(1);
        save(user);
        return user;
    }

    /** 用户登录，返回token */
    public String login(String username, String password) {
        User user = getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null) {
            throw new BizException("用户不存在");
        }
        String encryptedPwd = DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
        if (!encryptedPwd.equals(user.getPassword())) {
            throw new BizException("密码错误");
        }
        if (user.getStatus() != 1) {
            throw new BizException("账号已被禁用");
        }

        // 生成token存入Redis
        String token = UUID.randomUUID().toString().replace("-", "");
        redisTemplate.opsForValue().set(TOKEN_PREFIX + token, user.getId(), TOKEN_EXPIRE_HOURS, TimeUnit.HOURS);
        return token;
    }

    /** 根据token获取用户 */
    public User getUserByToken(String token) {
        Object userId = redisTemplate.opsForValue().get(TOKEN_PREFIX + token);
        if (userId == null) {
            return null;
        }
        return getById(Long.valueOf(userId.toString()));
    }

    /** 登出 */
    public void logout(String token) {
        redisTemplate.delete(TOKEN_PREFIX + token);
    }
}
