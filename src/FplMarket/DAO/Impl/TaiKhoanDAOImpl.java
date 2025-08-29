/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Entity.SanPhamTrenKe;

import FplMarket.Entity.TaiKhoan;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class TaiKhoanDAOImpl extends FplMarketDAO<TaiKhoan, String>{

    @Override
    public List<TaiKhoan> selectBySql(String sql, Object... args) {
        List<TaiKhoan> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    TaiKhoan entity=new TaiKhoan();
                    entity.setTenDangNhap(rs.getString("TenDangNhap"));
                    entity.setMatKhau(rs.getString("MatKhau"));
                    entity.setMaPinCC(rs.getString("MaPinCC"));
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

    @Override
    public List<TaiKhoan> selectAll() {
       String sql="select * from TaiKhoan";
        return selectBySql(sql);
    }

    @Override
    public TaiKhoan selectById(String id) {
        String sql="select * from TaiKhoan where TenDangNhap=?";
        List<TaiKhoan> list= selectBySql(sql, id);
        return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(TaiKhoan entity) {
        String sql="insert into TaiKhoan (TenDangNhap, MatKhau, MaPinCC, MaNV) values (?,?,?,?)";
        XJdbc.update(sql, entity.getTenDangNhap(),
                entity.getMatKhau(),
                entity.getMaPinCC(),
                entity.getMaNV());
    }

    @Override
    public void update(TaiKhoan entity) {
        String sql="update TaiKhoan set MatKhau=?, MaPinCC=?, MaNV=? where TenDangNhap=?";
        XJdbc.update(sql, entity.getMatKhau(),
                entity.getMaPinCC(),
                entity.getMaNV(),
                entity.getTenDangNhap());
    }

    @Override
    public void delete(String id) {
        String sql="delete from TaiKhoan where TenDangNhap=?";
        XJdbc.update(sql, id);
    }

    public TaiKhoan selectByMaNV(String id) {
        String sql="select * from TaiKhoan where MaNV=?";
        List<TaiKhoan> list= selectBySql(sql, id);
        return list.size()>0? list.get(0):null;
    }

    }
