package com.itnian.cn.turbo.admin;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = ("com.itnian.cn.turbo.admin"))
@EnableDubbo
public class NFTurboAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(NFTurboAdminApplication.class, args);
    }
}
