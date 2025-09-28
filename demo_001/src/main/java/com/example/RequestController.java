package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class RequestController {

    @RequestMapping("/request")
    public String request(HttpServletRequest req) throws ServletException, IOException {
        //getMethod，实现获取请求方法
        System.out.println("Request_Method: "+req.getMethod());
        //获取URL
        System.out.println("Request_URL: "+req.getRequestURL().toString());
        //获取请求头的 用户代理部分
        System.out.println("Request_Header: "+req.getHeader("User-Agent"));
        //获取URI
        System.out.println("Request_URI: "+req.getRequestURI());
        //获取协议版本
        System.out.println("Request_Protocol: "+req.getProtocol());
        //获取请求传入的参数中的name和age
        System.out.println("Request_Parameters { name: "+req.getParameter("name")+"; age: "+req.getParameter("age")+" }");

        //网页返回语句，我踢死你。
        return "dont look or get ur ass kicked boi";
    }
}
