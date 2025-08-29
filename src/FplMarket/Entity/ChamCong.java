/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Lenovo
 */
public class ChamCong {
    private int maCong;
    private String maNV;
    private LocalTime thoiGianBD;
    private LocalTime thoiGianKT;
    private LocalDate ngay;
    private float tongCong;

    public ChamCong(int maCong, String maNV, LocalTime thoiGianBD, LocalTime thoiGianKT, LocalDate ngay, float tongCong) {
        this.maCong = maCong;
        this.maNV = maNV;
        this.thoiGianBD = thoiGianBD;
        this.thoiGianKT = thoiGianKT;
        this.ngay = ngay;
        this.tongCong = tongCong;
    }

    // Constructor không có tham số
    public ChamCong() {
    }

    public int getMaCong() {
        return maCong;
    }

    public void setMaCong(int maCong) {
        this.maCong = maCong;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public LocalTime getThoiGianBD() {
        return thoiGianBD;
    }

    public void setThoiGianBD(LocalTime thoiGianBD) {
        this.thoiGianBD = thoiGianBD;
    }

    public LocalTime getThoiGianKT() {
        return thoiGianKT;
    }

    public void setThoiGianKT(LocalTime thoiGianKT) {
        this.thoiGianKT = thoiGianKT;
    }

    public LocalDate getNgay() {
        return ngay;
    }

    public void setNgay(LocalDate ngay) {
        this.ngay = ngay;
    }

    public float getTongCong() {
        return tongCong;
    }

    public void setTongCong(float tongCong) {
        this.tongCong = tongCong;
    }
}
