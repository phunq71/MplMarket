/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;


import FplMarket.Entity.DanhMucSanPham;
import java.sql.Timestamp;

import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DanhMucSanPhamDAOImpl extends FplMarket.DAO.FplMarketDAO<DanhMucSanPham,String>{

    @Override
    public List<DanhMucSanPham> selectBySql(String sql, Object... args) {
        List<DanhMucSanPham> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    DanhMucSanPham entity=new DanhMucSanPham();
                    entity.setMaDM(rs.getString("MaDM"));
                    entity.setTenDM(rs.getString("TenDM"));
                    entity.setMoTa(rs.getString("MoTa"));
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
    public List<DanhMucSanPham> selectAll() {
        String sql="select * from DanhMucSanPham";
        return selectBySql(sql);
    }

    @Override
    public DanhMucSanPham selectById(String id) {
      String sql ="select * from DanhMucSanPham where MaDM=?";
      List<DanhMucSanPham> list =selectBySql(sql, id);
      return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(DanhMucSanPham entity) {
        String sql ="insert into DanhMucSanPham(MaDM, TenDM, MoTa) values(?,?,?)";
        XJdbc.update(sql, entity.getMaDM(),
                entity.getTenDM(),
                entity.getMoTa());
    }

    @Override
    public void update(DanhMucSanPham entity) {
        String sql="update DanhMucSanPham set TenDM=?, MoTa=? Where MaDM=?";
        XJdbc.update(sql, entity.getTenDM(),
                entity.getMoTa(),
                entity.getMaDM());
    }

    @Override
    public void delete(String id) {
        String sql="delete from DanhMucSanPham where MaDM=?";
        XJdbc.update(sql, id);
    }
    
}
