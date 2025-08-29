/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.HoaDon;
import FplMarket.Utils.XDate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAOImpl extends FplMarketDAO<HoaDon, String>{

    public void insert(HoaDon model){
        String sql="INSERT INTO HoaDon (maHD, thoiGian, maKH, dungDiem, tongTien, ht_ThanhToan, maNV) VALUES (?, ?, ?, ?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaHD(), 
                XDate.localDateSangSQL(model.getThoiGian().toString()), 
                model.getMaKH(), 
                model.getDungDiem(), 
                model.getTongTien(), 
                model.isHtThanhToan(),
                model.getMaNV());
    }
    
    public void update(HoaDon model){
        String sql="UPDATE HoaDon SET ThoiGian=?, MaKH=?, ThoiLuong=?, MaKH=?, DungDiem=?, HT_ThanhToan=? WHERE MaHD=?";
        XJdbc.update(sql,
                XDate.localDateSangSQL(String.valueOf(model.getThoiGian())), 
                model.getMaKH(), 
                model.getDungDiem(), 
                model.getTongTien(), 
                model.isHtThanhToan(),
                model.getMaNV(),
                model.getMaHD());
    }
    
    public void delete(String MaHD){
        String sql="DELETE FROM HoaDon WHERE MaHD=?";
        XJdbc.update(sql, MaHD);
    }
    
    public List<HoaDon> selectAll(){
        String sql="SELECT * FROM HoaDon";
        return selectBySql(sql);
    }
    
    public HoaDon selectById(String macd){
        String sql="SELECT * FROM HoaDon WHERE MaHD=?";
        List<HoaDon> list = selectBySql(sql, macd);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    public List<HoaDon> selectBySql(String sql, Object...args){
        List<HoaDon> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    HoaDon entity = new HoaDon();
                    //maHD, thoiGian, maKH, dungDiem, tongTien, htThanhToan, maNV
                    entity.setMaHD(rs.getString("MaHD"));
                    entity.setThoiGian(rs.getTimestamp("ThoiGian").toLocalDateTime());
                    entity.setMaKH(rs.getString("MaKH"));
                    entity.setDungDiem(rs.getInt("DungDiem"));
                    entity.setTongTien(rs.getFloat("TongTien"));
                    entity.setHtThanhToan(rs.getBoolean("HT_ThanhToan"));
                    entity.setMaNV(rs.getString("MaNV"));
                    list.add(entity);
                }
            }
            finally{
                rs.getStatement().getConnection().close();
            }
        } 
        catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
    
    //Tính tổng tiền các hoá đơn chuyển khoản
    public static double tienChuyenKhoan(LocalDate date) {
        double totalRevenue = 0.0;
        String query = "SELECT SUM(TongTien) FROM HoaDon WHERE CAST(ThoiGian AS DATE) = ? AND HT_ThanhToan = 0";

        // Assuming XJdbc.query() executes the query and returns a ResultSet
        try (ResultSet resultSet = XJdbc.query(query, date)) {
            if (resultSet.next()) {
                totalRevenue = resultSet.getDouble(1); // Get the first column which is the sum
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Print stack trace for debugging
        }

        return totalRevenue;
    }
    
}
