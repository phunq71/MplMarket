package FplMarket.DAO.Impl;



import FplMarket.DAO.FplMarketDAO;
import FplMarket.Entity.PhieuNhapXuat;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class PhieuNhapXuatDAOImpl extends FplMarketDAO<PhieuNhapXuat,String>{

    @Override
    public void insert(PhieuNhapXuat entity) {
        String sql="insert into PhieuNhapXuat(MaNX,Ngay,MaKho,MaNV,Loai) values(?,?,?,?,?)";
        XJdbc.update(sql, entity.getMaNX(),
                entity.getNgay(),
                entity.getMaKho(),
                entity.getMaNV(),
                entity.isLoai());
    }

    @Override
    public void update(PhieuNhapXuat entity) {
       String sql="update PhieuNhapXuat set Ngay=?, MaKho=?, MaNV=?, Loai=? where MaNX=?";
       XJdbc.update(sql, entity.getNgay(),
               entity.getMaKho(),
               entity.getMaNV(),
               entity.isLoai(),
               entity.getMaNX());
    }

    @Override
    public void delete(String id) {
      String sql="delete from PhieuNhapXuat where MaNX=?";
      XJdbc.update(sql, id);
    }

    @Override
    public PhieuNhapXuat selectById(String id) {
        String sql="select * from PhieuNhapXuat where MaNX=?";
        List <PhieuNhapXuat> list=selectBySql(sql, id);
        return list.size()>0? list.get(0):null;
    }

    @Override
    public List<PhieuNhapXuat> selectAll() {
        String sql="select * from PhieuNhapXuat";
        return selectBySql(sql);
    }

    @Override
    public List<PhieuNhapXuat> selectBySql(String sql, Object... args) {
       List<PhieuNhapXuat> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    PhieuNhapXuat entity=new PhieuNhapXuat();
                    entity.setMaNX(rs.getString("MaNX"));
                    entity.setNgay(rs.getDate("Ngay").toLocalDate());
                    entity.setMaKho(rs.getString("MaKho"));
                    entity.setMaNV(rs.getString("MaNV"));
                    entity.setLoai(rs.getBoolean("Loai"));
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
