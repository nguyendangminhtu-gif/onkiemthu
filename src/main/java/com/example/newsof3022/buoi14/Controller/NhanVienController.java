package com.example.newsof3022.buoi14.Controller;

import com.example.newsof3022.buoi14.Model.ChucVu;
import com.example.newsof3022.buoi14.Model.NhanVien;
import com.example.newsof3022.buoi14.Service.ChucVuService;
import com.example.newsof3022.buoi14.Service.NhanVienService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/nhan-vien")
public class NhanVienController {
    @Autowired
    NhanVienService nhanVienService;

    @Autowired
    ChucVuService chucVuService;

    @ModelAttribute("listCV")
    List<ChucVu> getAllListChucVu(){
        return chucVuService.getAllChucVu();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model,@ModelAttribute("nv") NhanVien nhanVien){
        model.addAttribute("listNV", nhanVienService.getAllNhanVien());
        return "/nhanVien/hien-thi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("nv") @Valid NhanVien nhanVien, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listNV", nhanVienService.getAllNhanVien());
            return "/nhanVien/hien-thi";
        }
        nhanVienService.add(nhanVien);
        return "redirect:/nhan-vien/hien-thi";
    }

    @GetMapping("/remove")
    public String delete(@RequestParam("id") Integer id){
        nhanVienService.delete(id);
        return "redirect:/nhan-vien/hien-thi";
    }
}
