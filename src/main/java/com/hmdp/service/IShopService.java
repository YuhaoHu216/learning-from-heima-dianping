package com.hmdp.service;

import com.hmdp.dto.Result;
import com.hmdp.entity.Shop;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IShopService extends IService<Shop> {

    // 有缓存的查询
    Result queryById(Long id);

    // 有缓存更新的店铺更新
    Result update(Shop shop);

    // 店铺信息查询
    Result queryShopByType(Integer typeId, Integer current, Double x, Double y);
}
