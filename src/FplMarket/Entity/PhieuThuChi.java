/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

import java.time.LocalDateTime;

/**
 *
 * @author Lenovo
 */
public class PhieuThuChi {
    private String maThuChi;
    private LocalDateTime thoiGian;
    private float tien;
    private String maNV;
    private String ghiChu;
    private boolean loai;

    public PhieuThuChi(String maThuChi, LocalDateTime thoiGian, float tien, String maNV, String ghiChu, boolean loai) {
        this.maThuChi = maThuChi;
        this.thoiGian = thoiGian;
        this.tien = tien;
        this.maNV = maNV;
        this.ghiChu = ghiChu;
        this.loai = loai;
    }

    // Constructor không có tham số
    public PhieuThuChi() {
    }

    public String getMaThuChi() {
        return maThuChi;
    }

    public void setMaThuChi(String maThuChi) {
        this.maThuChi = maThuChi;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(LocalDateTime thoiGian) {
        this.thoiGian = thoiGian;
    }

    public float getTien() {
        return tien;
    }

    public void setTien(float tien) {
        this.tien = tien;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public boolean isLoai() {
        return loai;
    }

    public void setLoai(boolean loai) {
        this.loai = loai;
    }
}
