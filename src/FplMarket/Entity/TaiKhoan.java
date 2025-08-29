/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class TaiKhoan {
    private String tenDangNhap;
    private String matKhau;
    private String maPinCC;
    private String maNV;

    public TaiKhoan(String tenDangNhap, String matKhau, String maPinCC, String maNV) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.maPinCC = maPinCC;
        this.maNV = maNV;
    }

    // Constructor không có tham số
    public TaiKhoan() {
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getMaPinCC() {
        return maPinCC;
    }

    public void setMaPinCC(String maPinCC) {
        this.maPinCC = maPinCC;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
}
