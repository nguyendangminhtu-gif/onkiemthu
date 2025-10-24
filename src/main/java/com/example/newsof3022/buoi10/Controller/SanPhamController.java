package com.example.newsof3022.buoi10.Controller;

import com.example.newsof3022.buoi10.Model.DanhMuc;
import com.example.newsof3022.buoi10.Model.SanPham;
import com.example.newsof3022.buoi10.Repository.DanhMucRepository;
import com.example.newsof3022.buoi10.Repository.SanPhamRepository;
import com.example.newsof3022.buoi10.Service.DanhMucService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sanPham")
public class SanPhamController {
    @Autowired
    SanPhamRepository sanPhamRepository;

    @Autowired
    DanhMucService danhMucService;

    @ModelAttribute("listDM")
    List<DanhMuc> getListDanhMuc(){
        return danhMucService.getAllDanhMuc();
    }

    @GetMapping("/hienThi")
    public String hienThi(Model model, @ModelAttribute("sp") SanPham sanPham){
        model.addAttribute("listSP", sanPhamRepository.findAll());
        return "/sanPham/hienThi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("sp") @Valid SanPham sanPham, Errors errors) {
        if(errors.hasErrors()){
            model.addAttribute("listSP", sanPhamRepository.findAll());
            return "/sanPham/hienThi";
        }
        sanPhamRepository.save(sanPham);
        return "redirect:/sanPham/hienThi";
    }

    @GetMapping("/viewUpdate/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("sanPham", sanPhamRepository.findById(id).get());
        return "/sanPham/viewUpdate";
    }

    @PostMapping("/update")
    public String update(SanPham sanPham){
        sanPhamRepository.save(sanPham);
        return "redirect:/sanPham/hienThi";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id){
        sanPhamRepository.deleteById(id);
        return "redirect:/sanPham/hienThi";
    }

    @GetMapping("/phanTrang")
    public String phanTrang(@RequestParam(name="page", defaultValue = "0", required = false) Integer page, Model model){
        int pageSize = 2;
        Sort sort = Sort.by(Sort.Direction.DESC, "ten");
        Pageable pageable = PageRequest.of(page,pageSize,sort);
        model.addAttribute("page", sanPhamRepository.findAll(pageable));
        return "/sanPham/phanTrang";
    }

    @GetMapping("/search")
    public String search(@RequestParam("ten") String ten, Model model){
        model.addAttribute("listSP",sanPhamRepository.findSanPhamByTenContains(ten));
        return "/sanPham/hienThi";
    }
}
