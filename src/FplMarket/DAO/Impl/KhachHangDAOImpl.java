/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.KhachHang;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAOImpl extends FplMarketDAO<KhachHang, String>{

    public void insert(KhachHang model){
        String sql="INSERT INTO KhachHang (maKH, hoVaTen, gioiTinh, sdt, email, diaChi, diem, ngayTaoTK) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaKH(), 
                model.getHoVaTen(), 
                model.isGioiTinh(), 
                model.getSdt(), 
                model.getEmail(), 
                model.getDiaChi(),
                model.getDiem(),
                model.getNgayTaoTK());
    }
    
    public void update(KhachHang model){
        String sql="UPDATE KhachHang SET HoVaTen=?, gioiTinh=?, sdt=?, email=?, diaChi=?, diem=?, ngayTaoTK=? WHERE maKH=?";
        XJdbc.update(sql, 
                model.getHoVaTen(), 
                model.isGioiTinh(), 
                model.getSdt(), 
                model.getEmail(), 
                model.getDiaChi(),
                model.getDiem(),
                model.getNgayTaoTK(),
                model.getMaKH());
    }
    
    public void delete(String MaKH){
        String sql="DELETE FROM KhachHang WHERE MaKH=?";
        XJdbc.update(sql, MaKH);
    }
    
    public List<KhachHang> selectAll(){
        String sql="SELECT * FROM KhachHang";
        return selectBySql(sql);
    }
    
    public KhachHang selectById(String maKH){
        String sql="SELECT * FROM KhachHang WHERE MaKH=?";
        List<KhachHang> list = selectBySql(sql, maKH);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    public List<KhachHang> selectBySql(String sql, Object...args){
        List<KhachHang> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    KhachHang entity = new KhachHang();
                   // maKH, hoVaTen, gioiTinh, sdt, email, diaChi, diem, ngayTaoTK
                    entity.setMaKH(rs.getString("MaKH"));
                    entity.setHoVaTen(rs.getString("HoVaTen"));
                    entity.setGioiTinh(rs.getBoolean("GioiTinh"));
                    entity.setSdt(rs.getString("SDT"));
                    entity.setEmail(rs.getString("Email"));
                    entity.setDiaChi(rs.getString("DiaChi"));
                    entity.setDiem(rs.getInt("Diem"));
                    entity.setNgayTaoTK(rs.getDate("NgayTaoTK").toLocalDate());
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
}
