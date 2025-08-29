package FplMarket.DAO.impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.NhanVien;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAOImpl extends FplMarketDAO<NhanVien, String>{

    public void insert(NhanVien model){
        String sql="INSERT INTO NhanVien (MaNV, HoVaTenLot, TenNV, NgaySinh, GioiTinh, SDT, Email, DiaChi, Hinh, VaiTro) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaNV(), 
                model.getHoVaTenLot(), 
                model.getTenNV(),
                model.getNgaySinh(), 
                model.isGioiTinh(), 
                model.getSdt(), 
                model.getEmail(), 
                model.getDiaChi(), 
                model.getHinh(), 
                model.getVaiTro());
    }
    
    public void update(NhanVien model){
        String sql="UPDATE NhanVien SET HoVaTenLot=?, TenNV=?, NgaySinh=?, GioiTinh=?, SDT=?, Email=?, DiaChi=?, Hinh=?, VaiTro=? WHERE MaNV=?";
        XJdbc.update(sql, 
                model.getHoVaTenLot(), 
                model.getTenNV(), 
                model.getNgaySinh(), 
                model.isGioiTinh(), 
                model.getSdt(), 
                model.getEmail(), 
                model.getDiaChi(), 
                model.getHinh(), 
                model.getVaiTro(), 
                model.getMaNV());
    }
    
    public void delete(String MaNV){
        String sql="DELETE FROM NhanVien WHERE MaNV=?";
        XJdbc.update(sql, MaNV);
    }
    
    public List<NhanVien> selectAll(){
        String sql="SELECT * FROM NhanVien";
        return selectBySql(sql);
    }
    
    public NhanVien selectById(String MaNV){
        String sql="SELECT * FROM NhanVien WHERE MaNV=?";
        List<NhanVien> list = selectBySql(sql, MaNV);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    public List<NhanVien> selectBySql(String sql, Object...args){
        List<NhanVien> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    NhanVien entity = new NhanVien();
                    entity.setMaNV(rs.getString("MaNV"));
                    entity.setHoVaTenLot(rs.getString("HoVaTenLot"));
                    entity.setTenNV(rs.getString("TenNV"));
                    entity.setNgaySinh(rs.getDate("NgaySinh").toLocalDate());
                    entity.setGioiTinh(rs.getBoolean("GioiTinh"));
                    entity.setSdt(rs.getString("SDT"));
                    entity.setEmail(rs.getString("Email"));
                    entity.setDiaChi(rs.getString("DiaChi"));
                    entity.setHinh(rs.getString("Hinh"));
                    entity.setVaiTro(rs.getString("VaiTro"));
                    list.add(entity);
                }
            }
            finally{
                if (rs != null) {
                    rs.getStatement().getConnection().close();
                }
            }
        } 
        catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
}