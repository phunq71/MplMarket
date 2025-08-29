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
public class HoaDon {
    private String maHD;
    private LocalDateTime thoiGian;
    private String maKH;
    private int dungDiem;
    private float tongTien;
    private boolean htThanhToan;
    private String maNV;

    public HoaDon(String maHD, LocalDateTime thoiGian, String maKH, int dungDiem, float tongTien, boolean htThanhToan, String maNV) {
        this.maHD = maHD;
        this.thoiGian = thoiGian;
        this.maKH = maKH;
        this.dungDiem = dungDiem;
        this.tongTien = tongTien;
        this.htThanhToan = htThanhToan;
        this.maNV = maNV;
    }

    // Constructor không có tham số
    public HoaDon() {
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(LocalDateTime thoiGian) {
        this.thoiGian = thoiGian;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public int getDungDiem() {
        return dungDiem;
    }

    public void setDungDiem(int dungDiem) {
        this.dungDiem = dungDiem;
    }

    public float getTongTien() {
        return tongTien;
    }

    public void setTongTien(float tongTien) {
        this.tongTien = tongTien;
    }

    public boolean isHtThanhToan() {
        return htThanhToan;
    }

    public void setHtThanhToan(boolean htThanhToan) {
        this.htThanhToan = htThanhToan;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
}
