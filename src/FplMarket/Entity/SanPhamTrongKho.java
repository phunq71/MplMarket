/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class SanPhamTrongKho {
    private String maSP;
    private String maKho;
    private int soLuong;

    public SanPhamTrongKho(String maSP, String maKho, int soLuong) {
        this.maSP = maSP;
        this.maKho = maKho;
        this.soLuong = soLuong;
    }

    // Constructor không có tham số
    public SanPhamTrongKho() {
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getMaKho() {
        return maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
}
