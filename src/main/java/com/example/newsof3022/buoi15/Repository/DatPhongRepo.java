package com.example.newsof3022.buoi15.Repository;

import com.example.newsof3022.buoi15.Model.DatPhong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DatPhongRepo extends JpaRepository<DatPhong,Integer> {
    public List<DatPhong> getAllBySoDemDatBetween(Integer soDemMin, Integer soDemMax);
}
