/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAOChiTiet;
import FplMarket.Entity.ChiTietPhieuNhapXuat;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ChiTietPhieuNhapXuatDAOImpl extends FplMarketDAOChiTiet<ChiTietPhieuNhapXuat, String> {
    
    @Override
    public void insert(ChiTietPhieuNhapXuat model) {
        String sql = "INSERT INTO ChiTietPhieuNhapXuat (MaNX, MaSP, SoLuong) VALUES (?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaNX(), 
                model.getMaSP(), 
                model.getSoLuong());
    }
    
    @Override
    public void update(ChiTietPhieuNhapXuat model) {
        String sql = "UPDATE ChiTietPhieuNhapXuat SET SoLuong=? WHERE MaNX=? AND MaSP=?";
        XJdbc.update(sql, 
                model.getSoLuong(), 
                model.getMaNX(), 
                model.getMaSP());
    }
    
    @Override
    public void delete(String MaNX, String MaSP) {
        String sql = "DELETE FROM ChiTietPhieuNhapXuat WHERE MaNX=? AND MaSP=?";
        XJdbc.update(sql, MaNX, MaSP);
    }
    
    @Override
    public List<ChiTietPhieuNhapXuat> selectAll() {
        String sql = "SELECT * FROM ChiTietPhieuNhapXuat";
        return selectBySql(sql);
    }
    
    @Override
    public ChiTietPhieuNhapXuat selectById(String MaNX, String MaSP) {
        String sql = "SELECT * FROM ChiTietPhieuNhapXuat WHERE MaNX=? AND MaSP=?";
        List<ChiTietPhieuNhapXuat> list = selectBySql(sql, MaNX, MaSP);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    @Override
    public List<ChiTietPhieuNhapXuat> selectBySql(String sql, Object... args) {
        List<ChiTietPhieuNhapXuat> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while (rs.next()) {
                    ChiTietPhieuNhapXuat entity = new ChiTietPhieuNhapXuat();
                    entity.setMaNX(rs.getString("MaNX"));
                    entity.setMaSP(rs.getString("MaSP"));
                    entity.setSoLuong(rs.getInt("SoLuong"));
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