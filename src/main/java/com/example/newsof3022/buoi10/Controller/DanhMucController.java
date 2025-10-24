package com.example.newsof3022.buoi10.Controller;

import com.example.newsof3022.buoi10.Model.DanhMuc;
import com.example.newsof3022.buoi10.Service.DanhMucService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/danhMuc")
public class DanhMucController {
    @Autowired
    DanhMucService danhMucService;

    @GetMapping("/hienThi")
    public String hienThi(Model model) {
        model.addAttribute("danhSach", danhMucService.getAllDanhMuc());
        return "/danhMuc/hienThi";
    }

    @PostMapping("/add")
    public String add(DanhMuc danhMuc) {
        danhMucService.addDanhMuc(danhMuc);
        return "redirect:/danhMuc/hienThi";
    }

    @GetMapping("/viewUpdate/{id}")
    public String update(@PathVariable("id") Integer id, Model model){
        DanhMuc danhMuc = danhMucService.getDanhMucById(id);
        model.addAttribute("danhMuc",danhMuc);
        return "/danhMuc/viewUpdate";
    }

    @PostMapping("/update")
    public String update(DanhMuc danhMuc) {
        danhMucService.updateDanhMuc(danhMuc);
        return "redirect:/danhMuc/hienThi";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id){
        danhMucService.deleteDanhMucById(id);
        return "redirect:/danhMuc/hienThi";
    }
}
