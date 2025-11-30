package com.dick;

import org.junit.jupiter.api.Test;

import java.util.UUID;

public class UUIDTest {
    @Test
    public void testUUID() {
        int i =100;
        while (i-- != 0) {
            UUID uuid = UUID.randomUUID();
            String str = uuid.toString();
            System.out.println(str);
        }
    }
}
//UUID 是一种 固定格式的 128 位（128-bit）数据标识符，通常以字符串形式显示，但本质不是字符串。