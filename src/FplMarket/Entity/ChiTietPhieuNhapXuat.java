/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class ChiTietPhieuNhapXuat {
    private String maNX;
    private String maSP;
    private int soLuong;

    public ChiTietPhieuNhapXuat(String maNX, String maSP, int soLuong) {
        this.maNX = maNX;
        this.maSP = maSP;
        this.soLuong = soLuong;
    }

    // Constructor không có tham số
    public ChiTietPhieuNhapXuat() {
    }

    public String getMaNX() {
        return maNX;
    }

    public void setMaNX(String maNX) {
        this.maNX = maNX;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
}
