package com.example.newsof3022.buoi15.Repository;

import com.example.newsof3022.buoi15.Model.Phong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhongRepo extends JpaRepository<Phong,Integer> {
}
