/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class SanPhamTrenKe {
    private String maSP;
    private String maKe;
    private int soLuong;
    private int soLuongMD;

    public SanPhamTrenKe(String maSP, String maKe, int soLuong, int soLuongMD) {
        this.maSP = maSP;
        this.maKe = maKe;
        this.soLuong = soLuong;
        this.soLuongMD = soLuongMD;
    }

    // Constructor không có tham số
    public SanPhamTrenKe() {
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getMaKe() {
        return maKe;
    }

    public void setMaKe(String maKe) {
        this.maKe = maKe;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int getSoLuongMD() {
        return soLuongMD;
    }

    public void setSoLuongMD(int soLuongMD) {
        this.soLuongMD = soLuongMD;
    }
}
