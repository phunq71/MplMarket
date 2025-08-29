package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Entity.ChamCong;
import FplMarket.Utils.XJdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ChamCongDAOImpl extends FplMarketDAO<ChamCong, Integer> {
    
    @Override
    public void insert(ChamCong model) {
        String sql = "INSERT INTO ChamCong (MaNV, ThoiGian_BD, ThoiGian_KT, Ngay, TongCong)"
                + " VALUES (?, ?, ?, ?, ?)";
        XJdbc.update(sql, 
                model.getMaNV(), 
                model.getThoiGianBD(), 
                model.getThoiGianKT(), 
                model.getNgay(), 
                model.getTongCong());
    }
    
    @Override
    public void update(ChamCong model) {
        String sql = "UPDATE ChamCong SET MaNV=?, ThoiGian_BD=?, ThoiGian_KT=?, "
                + "Ngay=?, TongCong=? WHERE MaCong=?";
        XJdbc.update(sql, 
                model.getMaNV(), 
                model.getThoiGianBD(), 
                model.getThoiGianKT(), 
                model.getNgay(), 
                model.getTongCong(),
                model.getMaCong());
    }
    
    @Override
    public void delete(Integer MaCong) {
        String sql = "DELETE FROM ChamCong WHERE  MaCong=?";
        XJdbc.update(sql, MaCong);
    }
    
    @Override
    public List<ChamCong> selectAll() {
        String sql = "SELECT * FROM ChamCong";
        return selectBySql(sql);
    }
    
    @Override
    public ChamCong selectById(Integer MaCong) {
        String sql = "SELECT * FROM ChamCong WHERE MaCong=?";
        List<ChamCong> list = selectBySql(sql, MaCong);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    @Override
    public List<ChamCong> selectBySql(String sql, Object... args) {
        List<ChamCong> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while (rs.next()) {
                    ChamCong entity = new ChamCong();
                    entity.setMaCong(rs.getInt("MaCong"));
                    entity.setMaNV(rs.getString("MaNV"));
                    entity.setThoiGianBD(rs.getTime("ThoiGian_BD").toLocalTime());
                    entity.setThoiGianKT(rs.getTime("ThoiGian_KT").toLocalTime());
                    entity.setNgay(rs.getDate("Ngay").toLocalDate());
                    entity.setTongCong(rs.getFloat("TongCong"));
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