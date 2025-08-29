/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ThongKeDAO {
    private List<Object[]> getListOfArray(String sql, String[] cols, Object...args){
        try {
            List<Object[]> list=new ArrayList<>();
            ResultSet rs = XJdbc.query(sql, args);
            while(rs.next()){
                Object[] vals = new Object[cols.length];
                for(int i=0; i<cols.length; i++){
                    vals[i] = rs.getObject(cols[i]);
                }
                list.add(vals);
            }
            rs.getStatement().getConnection().close();
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    
    
    public List<Object[]> getDoanhThu(Integer year,String loai) {
        String sql = "SELECT Thang, TongSoLuongSanPhamBanRa, TongTien FROM dbo.GetMonthlySalesSummary(?, ?) ORDER BY Thang";
        String[] cols = {"Thang", "TongSoLuongSanPhamBanRa", "TongTien"};
        return getListOfArray(sql, cols, year, loai);
    }
    
    public List<Object[]> getDoanhThuKhuyenMai(Integer year) {
        String sql = "SELECT MaKM, TongSoLuongSanPhamBanDuoc, TongTienThuDuoc FROM dbo.GetSalesByPromotion(?) ORDER BY MaKM";
        String[] cols = {"MaKM", "TongSoLuongSanPhamBanDuoc", "TongTienThuDuoc"};
        return getListOfArray(sql, cols, year);
    }
    
    public List<Object[]> getKhachHang(Integer year) {
        String sql = "SELECT Thang, TongSoLuongKhachHangTaoMoi, SoLuongKhachHangConMuaHang FROM dbo.GetCustomerSummaryByMonth(?) ORDER BY Thang";
        String[] cols = {"Thang", "TongSoLuongKhachHangTaoMoi", "SoLuongKhachHangConMuaHang"};
        return getListOfArray(sql, cols, year);    
    }
    
    public List<Object[]> getTongKhachHang(String date) {
        String sql = "select count(makh) as Tongsoluongkhachhang from khachhang where khachhang.ngaytaotk <= ?";
        String[] cols = {"Tongsoluongkhachhang"};
        return getListOfArray(sql, cols, date);    
    }
    
    
}
