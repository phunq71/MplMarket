/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Entity.ChuongTrinhKhuyenMai;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ChuongTrinhKhuyenMaiDAOImpl extends FplMarketDAO<ChuongTrinhKhuyenMai, String> {
    
    @Override
    public void insert(ChuongTrinhKhuyenMai model) {
        String sql = "INSERT INTO ChuongTrinhKhuyenMai (MaKM, ThoiGian_BD, ThoiGian_KT, NoiDung) VALUES (?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaKM(), 
                model.getThoiGianBD(), 
                model.getThoiGianKT(), 
                model.getNoiDung());
    }
    
    @Override
    public void update(ChuongTrinhKhuyenMai model) {
        String sql = "UPDATE ChuongTrinhKhuyenMai SET ThoiGian_BD=?, ThoiGian_KT=?, NoiDung=? WHERE MaKM=?";
        XJdbc.update(sql, 
                model.getThoiGianBD(), 
                model.getThoiGianKT(), 
                model.getNoiDung(), 
                model.getMaKM());
    }
    
    @Override
    public void delete(String MaKM) {
        String sql = "DELETE FROM ChuongTrinhKhuyenMai WHERE MaKM=?";
        XJdbc.update(sql, MaKM);
    }
    
    @Override
    public List<ChuongTrinhKhuyenMai> selectAll() {
        String sql = "SELECT * FROM ChuongTrinhKhuyenMai";
        return selectBySql(sql);
    }
    
    @Override
    public ChuongTrinhKhuyenMai selectById(String MaKM) {
        String sql = "SELECT * FROM ChuongTrinhKhuyenMai WHERE MaKM=?";
        List<ChuongTrinhKhuyenMai> list = selectBySql(sql, MaKM);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    @Override
    public List<ChuongTrinhKhuyenMai> selectBySql(String sql, Object... args) {
        List<ChuongTrinhKhuyenMai> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while (rs.next()) {
                    ChuongTrinhKhuyenMai entity = new ChuongTrinhKhuyenMai();
                    entity.setMaKM(rs.getString("MaKM"));
                    entity.setThoiGianBD(rs.getTimestamp("ThoiGian_BD").toLocalDateTime());
                    entity.setThoiGianBD(rs.getTimestamp("ThoiGian_KT").toLocalDateTime());
                    entity.setNoiDung(rs.getFloat("NoiDung"));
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