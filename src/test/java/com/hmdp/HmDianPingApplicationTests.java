package com.hmdp;


import com.hmdp.service.IShopService;
import com.hmdp.service.impl.ShopServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@SpringBootTest
class HmDianPingApplicationTests {

    @Resource
    private ShopServiceImpl shopService;
    @Test
    void testSaveShop(){
        shopService.saveShop2Redis(1L,10L);
    }

    @Test
     void testTimeStamp(){
        LocalDateTime time = LocalDateTime.of(2025,8,14,21,30);
        long second = time.toEpochSecond(ZoneOffset.UTC);
        System.out.println(second);
    }




}
