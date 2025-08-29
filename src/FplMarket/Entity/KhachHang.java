/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class KhachHang {
    private String maKH;
    private String hoVaTen;
    private boolean gioiTinh;
    private String sdt;
    private String email;
    private String diaChi;
    private int diem;
    private LocalDate ngayTaoTK;

    public KhachHang(String maKH, String hoVaTen, boolean gioiTinh, String sdt, String email, String diaChi, int diem, LocalDate ngayTaoTK) {
        this.maKH = maKH;
        this.hoVaTen = hoVaTen;
        this.gioiTinh = gioiTinh;
        this.sdt = sdt;
        this.email = email;
        this.diaChi = diaChi;
        this.diem = diem;
        this.ngayTaoTK = ngayTaoTK;
    }

    // Constructor không có tham số
    public KhachHang() {
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getHoVaTen() {
        return hoVaTen;
    }

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public int getDiem() {
        return diem;
    }

    public void setDiem(int diem) {
        this.diem = diem;
    }

    public LocalDate getNgayTaoTK() {
        return ngayTaoTK;
    }

    public void setNgayTaoTK(LocalDate ngayTaoTK) {
        this.ngayTaoTK = ngayTaoTK;
    }
}
