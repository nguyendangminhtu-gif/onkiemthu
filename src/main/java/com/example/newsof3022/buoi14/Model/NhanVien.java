package com.example.newsof3022.buoi14.Model;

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
@Table(name="nhan_vien")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Ma nhan vien khong duoc de trong")
    @Column(name="ma_nhan_vien")
    private String maNhanVien;

    @NotBlank(message = "Ten nhan vien khong duoc de trong")
    @Column(name="ho_ten")
    private String tenNhanVien;

    @NotNull(message = "Gioi tinh khong duoc de trong")
    @Column(name="gioi_tinh")
    private Boolean gioiTinh;

    @NotBlank(message = "So dien thoai khong duoc de trong")
    @Column(name="so_dien_thoai")
    private String soDienThoai;

    @NotNull(message = "Ma chuc vu khong duoc de trong")
    @ManyToOne
    @JoinColumn(name="id_chuc_vu",referencedColumnName = "id")
    private ChucVu chucVu;
}
