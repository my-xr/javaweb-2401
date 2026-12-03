package com.gzu.ctts;

import com.gzu.ctts.common.jwt.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CttsApplicationTests {

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void contextLoads() {
    }

    @Test
    void testJwtUtil() {
        System.out.println(jwtUtil.generateToken(12L, "张三", "admin"));
    }

    // eyJhbGciOiJIUzM4NCJ9.eyJyb2xlIjoiYWRtaW4iLCJ1c2VySWQiOjEyLCJ1c2VybmFtZSI6IuW8oOS4iSIsInN1YiI6IuW8oOS4iSIsImlhdCI6MTc5NjE5NTMxMiwiZXhwIjoxNzk2MjAyNTEyfQ.GDiE7MJ1efYQJutJ8qN99H2XaXKO3NWTONKLvflJUvH_-1D5CyESa3ajP8f8YnaE

    @Test
    void testJwtUtilParse() {
        System.out.println(jwtUtil.validateToken("eyJhbGciOiJIUzM4NCJ9.eyJyb2xlIjoidXNlciIsInVzZXJJZCI6MTIsInVzZXJuYW1lIjoi5byg5LiJIiwic3ViIjoi5byg5LiJIiwiaWF0IjoxNzk2MTk1MzEyLCJleHAiOjE3OTYyMDI1MTJ9.GDiE7MJ1efYQJutJ8qN99H2XaXKO3NWTONKLvflJUvH_-1D5CyESa3ajP8f8YnaE"));
    }
}
