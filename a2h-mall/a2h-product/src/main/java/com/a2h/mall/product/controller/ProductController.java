package com.a2h.mall.product.controller;

import com.a2h.mall.common.result.R;
import com.a2h.mall.product.entity.Product;
import com.a2h.mall.product.service.ProductService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /** 发布商品/服务 */
    @PostMapping("/publish")
    public R<Product> publish(@RequestBody Product product) {
        return R.ok(productService.publish(product));
    }

    /** 搜索商品 */
    @GetMapping("/search")
    public R<Page<Product>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return R.ok(productService.search(keyword, type, location, page, size));
    }

    /** 商品详情 */
    @GetMapping("/{id}")
    public R<Product> detail(@PathVariable Long id) {
        return R.ok(productService.getDetail(id));
    }

    /** 我的商品列表 */
    @GetMapping("/my")
    public R<Page<Product>> myProducts(
            @RequestParam Long userId,
            @RequestParam(required = false) Integer type,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return R.ok(productService.listByUser(userId, type, page, size));
    }

    /** 更新商品 */
    @PutMapping("/{id}")
    public R<Void> update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        productService.updateById(product);
        return R.ok();
    }

    /** 删除商品(逻辑删除) */
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        productService.removeById(id);
        return R.ok();
    }
}
