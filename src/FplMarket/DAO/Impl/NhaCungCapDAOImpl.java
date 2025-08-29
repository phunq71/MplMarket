/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.NhaCungCap;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAOImpl extends FplMarketDAO<NhaCungCap, String>{

    public void insert(NhaCungCap model){
        String sql="INSERT INTO NhaCungCap (MaNCC, TenNCC, Email, SDT, DiaChi) VALUES (?, ?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaNCC(), 
                model.getTenNCC(), 
                model.getEmail(), 
                model.getSdt(), 
                model.getDiaChi());
    }
    
    public void update(NhaCungCap model){
        String sql="UPDATE NhaCungCap SET TenNCC, Email, SDT, DiaChi WHERE maNCC=?";
        XJdbc.update(sql, 
                model.getTenNCC(), 
                model.getEmail(), 
                model.getSdt(), 
                model.getDiaChi(),
                model.getMaNCC());
    }
    
    public void delete(String MaNCC){
        String sql="DELETE FROM NhaCungCap WHERE MaNCC=?";
        XJdbc.update(sql, MaNCC);
    }
    
    public List<NhaCungCap> selectAll(){
        String sql="SELECT * FROM NhaCungCap";
        return selectBySql(sql);
    }
    
    public NhaCungCap selectById(String maNCC){
        String sql="SELECT * FROM KhachHang WHERE MaKH=?";
        List<NhaCungCap> list = selectBySql(sql, maNCC);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    public List<NhaCungCap> selectBySql(String sql, Object...args){
        List<NhaCungCap> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    NhaCungCap entity = new NhaCungCap();
                   // MaNCC, TenNCC, Email, SDT, DiaChi
                    entity.setMaNCC(rs.getString("MaNCC"));
                    entity.setTenNCC(rs.getString("TenNCC"));
                    entity.setEmail(rs.getString("Email"));
                    entity.setSdt(rs.getString("SDT"));     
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
