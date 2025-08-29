/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;


import java.sql.Timestamp;

import FplMarket.Entity.PhieuThuChi;
import FplMarket.Utils.XDate;
import FplMarket.Utils.XJdbc;
import com.sun.jdi.connect.spi.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PhieuThuChiDAOImpl extends FplMarket.DAO.FplMarketDAO<PhieuThuChi,String>{

    @Override
    public List<PhieuThuChi> selectBySql(String sql, Object... args) {
        List<PhieuThuChi> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    PhieuThuChi entity=new PhieuThuChi();
                    entity.setMaThuChi(rs.getString("MaThuChi"));
                    Timestamp timestamp = rs.getTimestamp("ThoiGian");
                    entity.setThoiGian(timestamp.toLocalDateTime());
                    entity.setTien(rs.getFloat("Tien"));
                    entity.setGhiChu(rs.getString("GhiChu"));
                    entity.setMaNV(rs.getString("MaNV"));
                    entity.setLoai(rs.getBoolean("Loai"));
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
    

    @Override
    public List<PhieuThuChi> selectAll() {
        String sql="select * from PhieuThuChi";
        return selectBySql(sql);
    }

    @Override
    public PhieuThuChi selectById(String id) {
      String sql ="select * from PhieuThuChi where MaThuChi=?";
      List<PhieuThuChi> list =selectBySql(sql, id);
      return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(PhieuThuChi entity) {
        String sql ="insert into PhieuThuChi(MaThuChi, ThoiGian, Tien, MaNV, GhiChu, Loai) values(?,?,?,?,?,?)";
        XJdbc.update(
                sql, entity.getMaThuChi(),
                XDate.localDateSangSQL(String.valueOf(entity.getThoiGian())),
                entity.getTien(),
                entity.getMaNV(),
                entity.getGhiChu(),
                entity.isLoai()==true ? 1:0 );
    }

    @Override
    public void update(PhieuThuChi entity) {
        String sql="update PhieuThuChi set ThoiGian=?, Tien=?, MaNV=?, GhiChu=?, Loai=? where MaThuChi=?";
        XJdbc.update(sql,
                XDate.localDateSangSQL(String.valueOf(entity.getThoiGian())),
                entity.getTien(),
                entity.getMaNV(),
                entity.getGhiChu(),
                entity.isLoai(),
                entity.getMaThuChi());
    }

    @Override
    public void delete(String id) {
        String sql="delete from PhieuThuChi where MaThuChi=?";
        XJdbc.update(sql, id);
    }
    
    
    public static double tienThu_Chi(LocalDate date, int loai) {
        double totalRevenue = 0.0;
        String query = "SELECT SUM(Tien) FROM PhieuThuChi WHERE CAST(ThoiGian AS DATE) = ? AND Loai = ?";

        // Assuming XJdbc.query() executes the query and returns a ResultSet
        try (ResultSet resultSet = XJdbc.query(query, date, loai)) {
            if (resultSet.next()) {
                totalRevenue = resultSet.getDouble(1); // Get the first column which is the sum
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Print stack trace for debugging
        }

        return totalRevenue;
    }
   
}
