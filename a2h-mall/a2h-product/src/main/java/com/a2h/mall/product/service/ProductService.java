package com.a2h.mall.product.service;

import com.a2h.mall.common.exception.BizException;
import com.a2h.mall.product.entity.Product;
import com.a2h.mall.product.mapper.ProductMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class ProductService extends ServiceImpl<ProductMapper, Product> {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String PRODUCT_CACHE_PREFIX = "product:detail:";

    /** 发布商品/服务帖 */
    public Product publish(Product product) {
        product.setStatus(2); // 直接上架(简化流程)
        product.setViewCount(0);
        save(product);
        return product;
    }

    /** 搜索商品 */
    public Page<Product> search(String keyword, Integer type, String location, int page, int size) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 2); // 只搜已上架
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Product::getTitle, keyword).or().like(Product::getContent, keyword));
        }
        if (type != null) {
            wrapper.eq(Product::getType, type);
        }
        if (StringUtils.hasText(location)) {
            wrapper.like(Product::getServiceLocation, location);
        }
        wrapper.orderByDesc(Product::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }

    /** 获取商品详情(带缓存) */
    public Product getDetail(Long id) {
        String cacheKey = PRODUCT_CACHE_PREFIX + id;
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            return (Product) cached;
        }

        Product product = getById(id);
        if (product == null || product.getStatus() != 2) {
            throw new BizException("商品不存在或已下架");
        }

        // 浏览量+1
        product.setViewCount(product.getViewCount() + 1);
        updateById(product);

        // 缓存1小时
        redisTemplate.opsForValue().set(cacheKey, product, 1, TimeUnit.HOURS);
        return product;
    }

    /** 查询用户自己的商品列表 */
    public Page<Product> listByUser(Long userId, Integer type, int page, int size) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getUserId, userId);
        if (type != null) {
            wrapper.eq(Product::getType, type);
        }
        wrapper.orderByDesc(Product::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }
}
