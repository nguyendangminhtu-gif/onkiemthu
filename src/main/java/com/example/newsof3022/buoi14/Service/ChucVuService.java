package com.example.newsof3022.buoi14.Service;

import com.example.newsof3022.buoi14.Model.ChucVu;
import com.example.newsof3022.buoi14.Repository.ChucVuRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChucVuService {
    @Autowired
    ChucVuRepo chucVuRepo;

    public List<ChucVu> getAllChucVu(){
        return chucVuRepo.findAll();
    }
}
