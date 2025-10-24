package com.example.newsof3022.buoi10.Service;

import com.example.newsof3022.buoi10.Model.DanhMuc;
import com.example.newsof3022.buoi10.Repository.DanhMucRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DanhMucService {
    @Autowired
    DanhMucRepository danhMucRepository;

    public List<DanhMuc> getAllDanhMuc(){
        return danhMucRepository.findAll();
    }

    public DanhMuc getDanhMucById(Integer id){
        return danhMucRepository.findById(id).get();
    }

    public void addDanhMuc(DanhMuc danhMuc){
        danhMucRepository.save(danhMuc);
    }

    public void updateDanhMuc(DanhMuc danhMuc){
        danhMucRepository.save(danhMuc);
    }

    public void deleteDanhMucById(Integer id){
        danhMucRepository.deleteById(id);
    }
}
