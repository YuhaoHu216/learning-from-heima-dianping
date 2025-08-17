package com.hmdp.service;

import com.hmdp.dto.Result;
import com.hmdp.entity.VoucherOrder;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IVoucherOrderService extends IService<VoucherOrder> {

    // 购买秒杀优惠卷
    Result seckillVoucher(Long voucherId);

    // 为代理创建的方法
    void createVoucherOrder(VoucherOrder voucherOrder);
}
