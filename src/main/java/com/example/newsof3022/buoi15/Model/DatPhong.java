package com.example.newsof3022.buoi15.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="dat_phong")
public class DatPhong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Ten khach hang khong duoc de trong")
    @Column(name="ten_khach_hang")
    private String tenKhachHang;

    @NotNull(message = "So dem dat khong duoc de trong")
    @Column(name="so_dem_dat")
    private Integer soDemDat;

    @NotNull(message = "Trang thai khong duoc de trong")
    @Column(name="trang_thai")
    private Boolean trangThai;

    @NotNull(message = "Phong khong duoc de trong")
    @ManyToOne
    @JoinColumn(name="id_phong" , referencedColumnName = "id")
    private Phong phong;
}
