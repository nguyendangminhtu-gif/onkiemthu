package com.example.newsof3022.buoi15.Service;

import com.example.newsof3022.buoi15.Model.DatPhong;
import com.example.newsof3022.buoi15.Repository.DatPhongRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatPhongService {
    @Autowired
    DatPhongRepo datPhongRepo;

    public List<DatPhong> getAllDatPhong(){
        return datPhongRepo.findAll();
    }

    public DatPhong viewUpdate(Integer id){
        return datPhongRepo.findById(id).get();
    }

    public void add(DatPhong datPhong){
        datPhongRepo.save(datPhong);
    }

    public void update(DatPhong datPhong){
        datPhongRepo.save(datPhong);
    }

    public void delete(Integer id){
        datPhongRepo.deleteById(id);
    }

    public Page<DatPhong> getAllDatPhongPhanTrang(Pageable pageable){
        return datPhongRepo.findAll(pageable);
    }

    public List<DatPhong> getAllDatPhongSearch(Integer soDemMin, Integer soDemMax){
        return datPhongRepo.getAllBySoDemDatBetween(soDemMin,soDemMax);
    }

    public List<DatPhong> getAllDatPhongSort(Sort sort){
        return datPhongRepo.findAll(sort);
    }
}
