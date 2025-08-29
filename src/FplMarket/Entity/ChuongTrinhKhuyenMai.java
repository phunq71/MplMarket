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
public class ChuongTrinhKhuyenMai {
    private String maKM;
    private LocalDateTime thoiGianBD;
    private LocalDateTime thoiGianKT;
    private float noiDung;

    public ChuongTrinhKhuyenMai(String maKM, LocalDateTime thoiGianBD, LocalDateTime thoiGianKT, float noiDung) {
        this.maKM = maKM;
        this.thoiGianBD = thoiGianBD;
        this.thoiGianKT = thoiGianKT;
        this.noiDung = noiDung;
    }

    public ChuongTrinhKhuyenMai() {
    }
    
    
    
    public String getMaKM() {
        return maKM;
    }

    public void setMaKM(String maKM) {
        this.maKM = maKM;
    }

    public LocalDateTime getThoiGianBD() {
        return thoiGianBD;
    }

    public void setThoiGianBD(LocalDateTime thoiGianBD) {
        this.thoiGianBD = thoiGianBD;
    }

    public LocalDateTime getThoiGianKT() {
        return thoiGianKT;
    }

    public void setThoiGianKT(LocalDateTime thoiGianKT) {
        this.thoiGianKT = thoiGianKT;
    }

    public float getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(float noiDung) {
        this.noiDung = noiDung;
    }
}
