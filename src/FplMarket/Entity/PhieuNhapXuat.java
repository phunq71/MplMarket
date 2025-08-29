/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

import java.time.LocalDate;

/**
 *
 * @author Lenovo
 */
public class PhieuNhapXuat {
    private String maNX;
    private LocalDate ngay;
    private String maKho;
    private String maNV;
    private boolean loai;

    public PhieuNhapXuat(String maNX, LocalDate ngay, String maKho, String maNV, boolean loai) {
        this.maNX = maNX;
        this.ngay = ngay;
        this.maKho = maKho;
        this.maNV = maNV;
        this.loai = loai;
    }

    // Constructor không có tham số
    public PhieuNhapXuat() {
    }

    public String getMaNX() {
        return maNX;
    }

    public void setMaNX(String maNX) {
        this.maNX = maNX;
    }

    public LocalDate getNgay() {
        return ngay;
    }

    public void setNgay(LocalDate ngay) {
        this.ngay = ngay;
    }

    public String getMaKho() {
        return maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public boolean isLoai() {
        return loai;
    }

    public void setLoai(boolean loai) {
        this.loai = loai;
    }
}
