/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAOChiTiet;
import FplMarket.Entity.ChiTietHoaDon;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ChiTietHoaDonDAOImpl extends FplMarketDAOChiTiet<ChiTietHoaDon, String> {
    
    @Override
    public void insert(ChiTietHoaDon model) {
        String sql = "INSERT INTO ChiTietHoaDon (MaSP, MaHD, SoLuong, DonGia) VALUES (?, ?,?, ?)";
        XJdbc.update(sql, 
                model.getMaSP(), 
                model.getMaHD(), 
                model.getSoLuong(),
                model.getDonGia());
    }
    
    @Override
    public void update(ChiTietHoaDon model) {
        String sql = "UPDATE ChiTietHoaDon SET SoLuong=? WHERE MaSP=? AND MaHD=?";
        XJdbc.update(sql, 
                model.getSoLuong(), 
                model.getMaSP(), 
                model.getMaHD());
    }
    
    @Override
    public void delete(String MaSP, String MaHD) {
        String sql = "DELETE FROM ChiTietHoaDon WHERE MaSP=? AND MaHD=?";
        XJdbc.update(sql, MaSP, MaHD);
    }
    
    @Override
    public List<ChiTietHoaDon> selectAll() {
        String sql = "SELECT * FROM ChiTietHoaDon";
        return selectBySql(sql);
    }
    
    @Override
    public ChiTietHoaDon selectById(String MaSP, String MaHD) {
        String sql = "SELECT * FROM ChiTietHoaDon WHERE MaSP=? AND MaHD=?";
        List<ChiTietHoaDon> list = selectBySql(sql, MaSP, MaHD);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    @Override
    public List<ChiTietHoaDon> selectBySql(String sql, Object... args) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while (rs.next()) {
                    ChiTietHoaDon entity = new ChiTietHoaDon();
                    entity.setMaSP(rs.getString("MaSP"));
                    entity.setMaHD(rs.getString("MaHD"));
                    entity.setSoLuong(rs.getInt("SoLuong"));
                    entity.setDonGia(rs.getFloat("DonGia"));
                    list.add(entity);
                }
            } finally {
                if (rs != null) {
                    rs.getStatement().getConnection().close();
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
}