package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

//演示如何构建一个Http的响应
@RestController
public class ResponseController {

//    //方法一，用HttpServletRequest构建
//    @RequestMapping("/response")
//    public void response(HttpServletResponse res) throws ServletException, IOException {
//        res.setStatus(200);
//        res.setHeader("name","Alkem");
//        res.getWriter().write("<h1>DONT LOOK OR GET YOUR ASS KICKED</h1>");
//    }

    //方法二，用Spring提供的ResponseEntity构建，直接tm返回一个ResponseEntity
    @RequestMapping("/response")
    public ResponseEntity<String> response(){
        //链式编程格式
        return ResponseEntity
                .status(200)    //设置状态码
                .header("name","Alkem","Exilon")    //设置响应头
                .body("<h1>DONT LOOK OR GET YOUR ASS KICKED</h1>"); //设置响应体
    }
}
