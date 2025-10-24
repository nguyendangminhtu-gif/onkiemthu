package com.example.newsof3022.buoi15.Controller;

import com.example.newsof3022.buoi15.Model.DatPhong;
import com.example.newsof3022.buoi15.Model.Phong;
import com.example.newsof3022.buoi15.Repository.PhongRepo;
import com.example.newsof3022.buoi15.Service.DatPhongService;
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
@RequestMapping("/dat-phong")
public class DatPhongController {
    @Autowired
    DatPhongService datPhongService;

    @Autowired
    PhongRepo phongRepo;

    @ModelAttribute("listP")
    List<Phong> getAllListPhong(){
       return phongRepo.findAll();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model, @ModelAttribute("dp")DatPhong datPhong){
        model.addAttribute("listDP", datPhongService.getAllDatPhong());
        return "/dat-phong/hien-thi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("dp")@Valid DatPhong datPhong, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listDP", datPhongService.getAllDatPhong());
            return "/dat-phong/hien-thi";
        }
        datPhongService.add(datPhong);
        return "redirect:/dat-phong/hien-thi";
    }

    @GetMapping("/view-update/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model){
        DatPhong datPhong = datPhongService.viewUpdate(id);
        model.addAttribute("dp",datPhong);
        return "/dat-phong/view-update";
    }

    @PostMapping("/update")
    public String update(Model model, @ModelAttribute("dp") @Valid DatPhong datPhong, Errors errors){
        if(errors.hasErrors()){
            return "/dat-phong/view-update";
        }
        datPhongService.update(datPhong);
        return "redirect:/dat-phong/hien-thi";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id){
        datPhongService.delete(id);
        return "redirect:/dat-phong/hien-thi";
    }

    @GetMapping("/phan-trang")
    public String phanTrang(@RequestParam(name="page",defaultValue = "0",required = false) Integer page, Model model, @ModelAttribute("dp") DatPhong datPhong){
        int pageSize = 3;
        Pageable pageable = PageRequest.of(page,pageSize);
        model.addAttribute("page",datPhongService.getAllDatPhongPhanTrang(pageable));
        return "/dat-phong/phan-trang";
    }

    @GetMapping("/tim-kiem")
    public String timKiem(@RequestParam("soDemMin") Integer soDemMin, @RequestParam("soDemMax") Integer soDemMax, Model model, @ModelAttribute("dp") DatPhong datPhong){
        model.addAttribute("listDP", datPhongService.getAllDatPhongSearch(soDemMin,soDemMax));
        return "/dat-phong/hien-thi";
    }

    @GetMapping("/sap-xep")
    public String sapXep(Model model, @ModelAttribute("dp")DatPhong datPhong){
        Sort sort = Sort.by(Sort.DEFAULT_DIRECTION.DESC,"tenKhachHang");
        model.addAttribute("listDP", datPhongService.getAllDatPhongSort(sort));
        return "/dat-phong/hien-thi";
    }
}
