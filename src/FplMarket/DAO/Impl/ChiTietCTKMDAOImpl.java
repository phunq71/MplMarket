/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAOChiTiet;
import FplMarket.Entity.ChiTietCTKM;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ChiTietCTKMDAOImpl extends FplMarketDAOChiTiet<ChiTietCTKM, String> {
    
    @Override
    public void insert(ChiTietCTKM model) {
        String sql = "INSERT INTO ChiTietCTKM (MaKM, MaSP, SoLuong) VALUES (?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaKM(), 
                model.getMaSP(), 
                model.getSoLuong());
    }
    
    @Override
    public void update(ChiTietCTKM model) {
        // Phương thức này không được sử dụng vì bảng này không có bản cập nhật trên khóa chính.
    }
    
    
    @Override
    public void delete(String MaKM, String MaSP) {
        String sql = "DELETE FROM ChiTietCTKM WHERE MaKM=? AND MaSP=?";
        XJdbc.update(sql, MaKM, MaSP);
    }
    
    @Override
    public List<ChiTietCTKM> selectAll() {
        String sql = "SELECT * FROM ChiTietCTKM";
        return selectBySql(sql);
    }
    
    
    @Override
    public ChiTietCTKM selectById(String MaKM, String MaSP) {
        String sql = "SELECT * FROM ChiTietCTKM WHERE MaKM=? AND MaSP=?";
        List<ChiTietCTKM> list = selectBySql(sql, MaKM, MaSP);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    @Override
    public List<ChiTietCTKM> selectBySql(String sql, Object... args) {
        List<ChiTietCTKM> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while (rs.next()) {
                    ChiTietCTKM entity = new ChiTietCTKM();
                    entity.setMaKM(rs.getString("MaKM"));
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