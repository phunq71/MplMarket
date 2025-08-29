/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class ChiTietCTKM {
    private String maKM;
    private String maSP;
    private int soLuong;

    public ChiTietCTKM(String maKM, String maSP, int soLuong) {
        this.maKM = maKM;
        this.maSP = maSP;
        this.soLuong = soLuong;
    }

    // Constructor không có tham số
    public ChiTietCTKM() {
    }

    public String getMaKM() {
        return maKM;
    }

    public void setMaKM(String maKM) {
        this.maKM = maKM;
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
