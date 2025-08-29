
package FplMarket.DAO.Impl;


import FplMarket.DAO.FplMarketDAOChiTiet;
import FplMarket.Entity.PhieuThuChi;
import FplMarket.Entity.SanPham;

import FplMarket.Entity.SanPhamTrenKe;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class SanPhamTrenKeDAOImpl extends FplMarketDAOChiTiet<SanPhamTrenKe, String>{

    @Override
    public List<SanPhamTrenKe> selectBySql(String sql, Object... args) {
        List<SanPhamTrenKe> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    SanPhamTrenKe entity=new SanPhamTrenKe();
                    entity.setMaSP(rs.getString("MaSP"));
                    entity.setMaKe(rs.getString("MaKe"));
                    entity.setSoLuong(rs.getInt("SoLuong"));
                    entity.setSoLuongMD(rs.getInt("SoLuongMD"));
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
    public List<SanPhamTrenKe> selectAll() {
        String sql="select * from SanPhamTrenKe";
        return selectBySql(sql);
    }

    @Override
    public SanPhamTrenKe selectById(String id1, String id2) {
        String sql="select * from SanPhamTrenKe where MaSP=?, MaKe=?";
        List<SanPhamTrenKe> list =selectBySql(sql, id1, id2);
        return list.size()>0? list.get(0):null;
    }

    @Override
    public void insert(SanPhamTrenKe entity) {
        String sql="insert into SanPhamTrenKe (MaSP, MaKe, SoLuong, SoLuongMD) values (?,?,?,?)";
        XJdbc.update(sql, entity.getMaSP(),
                entity.getMaKe(),
                entity.getSoLuong(),
                entity.getSoLuongMD());
    }

    @Override
    public void update(SanPhamTrenKe entity) {
        String sql="update SanPhamTrenKe set SoLuong=?, SoLuongMD=? where MaSP=? and MaKe=?";
        XJdbc.update(sql, entity.getSoLuong(),
                entity.getSoLuongMD(),
                entity.getMaSP(),
                entity.getMaKe());
    }

    @Override
    public void delete(String id1, String id2) {
        String sql="delete from SanPhamTrenKe where MaSP=? and MaKe=?";
        XJdbc.update(sql, id1, id2);
    }

    
}
