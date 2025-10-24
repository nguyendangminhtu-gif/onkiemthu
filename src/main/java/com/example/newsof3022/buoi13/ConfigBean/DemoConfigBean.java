package com.example.newsof3022.buoi13.ConfigBean;

import com.example.newsof3022.buoi13.Model.CapSach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoConfigBean {
    @Bean
    public CapSach createCapSachBean(){
        return new CapSach(1,"abc");
    }
}
