package com.example.newsof3022.buoi10.Repository;

import com.example.newsof3022.buoi10.Model.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham,Integer> {
    public List<SanPham> findSanPhamByTenContains(String ten);

    @Query(value="select sp from SanPham sp where sp.gia between :min and :max")
    public List<SanPham> timKiemSanPhamTheoGia(@Param("min") Float min, @Param("max") Float max);
}
