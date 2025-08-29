/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Entity.PhieuThuChi;
import FplMarket.Entity.SanPham;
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
public class SanPhamDAOImpl extends FplMarketDAO<SanPham, String>{

    @Override
    public List<SanPham> selectBySql(String sql, Object... args) {
        List<SanPham> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    SanPham entity=new SanPham();
                    entity.setMaSP(rs.getString("MaSP"));
                    entity.setTenSP(rs.getString("TenSP"));
                    entity.setGia(rs.getFloat("Gia"));
                    entity.setHinh(rs.getString("Hinh"));
                    entity.setMoTa(rs.getString("MoTa"));
                    entity.setMaDM(rs.getString("MaDM"));
                    entity.setMaNCC(rs.getString("MaNCC"));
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
    public List<SanPham> selectAll() {
        String sql="select *from SanPham";
        return selectBySql(sql);
    }

    @Override
    public SanPham selectById(String id) {
        String sql="select * from SanPham where MaSP=?";
        List<SanPham> list = selectBySql(sql, id);
        return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(SanPham entity) {
        String sql="insert into SanPham(MaSP,TenSP,Gia,Hinh,MoTa,MaDM,MaNCC) values (?,?,?,?,?,?,?)";
        XJdbc.update(sql, entity.getMaSP(),
                entity.getTenSP(),
                entity.getGia(),
                entity.getHinh(),
                entity.getMoTa(),
                entity.getMaDM(),
                entity.getMaNCC());
    }

    @Override
    public void update(SanPham entity) {
        String sql="update SanPham set TenSP=?, Gia=?, Hinh=?, MoTa=?, MaDM=?, MaNCC=? where MaSP=?";
        XJdbc.update(sql, entity.getTenSP(),
                entity.getGia(),
                entity.getHinh(),
                entity.getMoTa(),
                entity.getMaDM(),
                entity.getMaNCC(),
                entity.getMaSP());
    }

    @Override
    public void delete(String id) {
        String sql="delete from SanPham where MaSP=?";
        XJdbc.update(sql, id);
    }
    
}
