package com.zjsru.demo_002;

import com.zjsru.demo_002.Entity.User;
import com.zjsru.demo_002.Mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Demo002ApplicationTests {

    @Autowired
    public UserMapper userMapper;

    @Test
    public void test(){
        List<User> users = userMapper.findAll();
        users.forEach(System.out::println);
    }

}
