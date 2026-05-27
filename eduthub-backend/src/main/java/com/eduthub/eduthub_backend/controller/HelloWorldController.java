package com.eduthub.eduthub_backend.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class HelloWorldController {
    private final Environment environment;
    @Value("${spring.application.name}")
    private String appName;
    public HelloWorldController(Environment environment){
        this.environment = environment;
    }

    @GetMapping("helloworld")
    public String helloworld(){
        return "helloworld";
    }
    @GetMapping("/env")
    public String getEnvironmentalVaraiables(){
        String port = environment.getProperty("server.port");
        return "App name :" + appName + "port:" + port;


    }

}


