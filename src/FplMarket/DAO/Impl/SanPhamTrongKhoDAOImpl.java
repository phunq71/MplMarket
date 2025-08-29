/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAOChiTiet;
import FplMarket.Entity.PhieuThuChi;
import FplMarket.Entity.SanPhamTrongKho;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class SanPhamTrongKhoDAOImpl extends FplMarketDAOChiTiet<SanPhamTrongKho,String>{

    @Override
    public List selectBySql(String sql, Object... args) {
        List<SanPhamTrongKho> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    SanPhamTrongKho entity=new SanPhamTrongKho();
                    entity.setMaSP(rs.getString("MaSp"));
                    entity.setMaKho(rs.getString("MaKho"));
                    entity.setSoLuong(rs.getInt("SoLuong"));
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
    public List<SanPhamTrongKho> selectAll() {
       String sql="select * from SanPhamTrongKho";
       return selectBySql(sql);
    }

    @Override
    public SanPhamTrongKho selectById(String id1, String id2) {
        String sql="select * from SanPhamTrongKho where MaSP=? and MaKho=?";
        List<SanPhamTrongKho> list=selectBySql(sql, id1, id2);
        return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(SanPhamTrongKho entity) {
        String sql="insert into SanPhamTrongKho (MaSP, MaKho, SoLuong) values (?,?,?)";
        XJdbc.update(sql, entity.getMaSP(), entity.getMaKho(), entity.getSoLuong());
    }

    @Override
    public void update(SanPhamTrongKho entity) {
        String sql="update SanPhamTrongKho set SoLuong=? where MaSP=? and MaKho=?";
        XJdbc.update(sql, entity.getSoLuong(), entity.getMaSP(), entity.getMaKho());
    }

    @Override
    public void delete(String id1, String id2) {
        String sql="delete from SanPhamTrongKho where MaSP=? and MaKho=?";
        XJdbc.update(sql, id1, id2);
    }
    
}
