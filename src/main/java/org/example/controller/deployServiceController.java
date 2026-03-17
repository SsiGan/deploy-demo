package org.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deployServer")
public class deployServiceController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/test")
    public String test(){
        return "test pass";
    }

    @GetMapping("/loadBalancerTest")
    public String loadBalancerTest(){
        return "Response from instance [Port: " + port + "]";
    }

}
