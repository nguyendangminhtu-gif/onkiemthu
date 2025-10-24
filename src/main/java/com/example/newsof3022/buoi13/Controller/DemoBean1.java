package com.example.newsof3022.buoi13.Controller;

import com.example.newsof3022.buoi13.Model.CapSach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/demoBean1")
public class DemoBean1 {
    @Autowired
    CapSach capSach;

    @GetMapping("/test")
    @ResponseBody
    public CapSach getCapSach(){
        return capSach;
    }

    @GetMapping("/edit")
    @ResponseBody
    public CapSach editCapSach(){
        capSach.setId(999);
        return capSach;
    }
}
