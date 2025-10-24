package com.example.newsof3022.buoi14.Repository;

import com.example.newsof3022.buoi14.Model.ChucVu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChucVuRepo extends JpaRepository<ChucVu,Integer> {

}
