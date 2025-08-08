package com.qu.test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;

public class JedisTest {
    private Jedis jedis;
    @BeforeEach
    void setUp() {
        jedis = new Jedis("192.168.1.22", 6379);
        jedis.auth("23456");
        jedis.select(0);
    }
    @Test
    void testString() {
        String set =jedis.set("name", "zhangsan");
         System.out.println("set="+set);
        String name = jedis.get("name");
        System.out.println("name="+name);
    }
    @AfterEach
    void tearDown() {
        if (jedis != null) {
            jedis.close();
        }
    }
}
