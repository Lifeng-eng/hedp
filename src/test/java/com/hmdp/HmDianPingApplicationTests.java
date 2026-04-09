package com.hmdp;

import com.hmdp.config.RedisConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.client.RestTemplate;

@SpringBootTest
class HmDianPingApplicationTests {


    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    @Test
    public void testRedis() {
        // 存入数据
        redisTemplate.opsForValue().set("test:key", "Hello Upstash!");

        // 读取数据
        Object value = redisTemplate.opsForValue().get("test:key");
        System.out.println("从Redis获取的值: " + value);
    }
}
