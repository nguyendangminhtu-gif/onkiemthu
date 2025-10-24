package com.example.newsof3022.buoi14.Service;

import com.example.newsof3022.buoi14.Model.NhanVien;
import com.example.newsof3022.buoi14.Repository.NhanVienRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NhanVienService {
    @Autowired
    NhanVienRepo nhanVienRepo;

    public List<NhanVien> getAllNhanVien(){
        return nhanVienRepo.findAll();
    }

    public NhanVien viewUpdate(Integer id){
        return nhanVienRepo.findById(id).get();
    }

    public void add(NhanVien nhanVien){
        nhanVienRepo.save(nhanVien);
    }

    public void update(NhanVien nhanVien){
        nhanVienRepo.save(nhanVien);
    }

    public void delete(Integer id){
        nhanVienRepo.deleteById(id);
    }
}
