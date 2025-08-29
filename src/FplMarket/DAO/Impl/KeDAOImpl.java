
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.Ke;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KeDAOImpl extends FplMarketDAO<Ke, String>{

    public void insert(Ke model){
        String sql="INSERT INTO Ke(MaKe, MoTa) VALUES (?, ?)";
        XJdbc.update(sql, 
                model.getMaKe(), 
                model.getMoTa());
    }
    
    public void update(Ke model){
        String sql="UPDATE Ke SET MoTa = ? where MaKe = ?";
        XJdbc.update(sql, 
                model.getMaKe(), 
                model.getMoTa());
    }
    
    public void delete(String MaKe){
        String sql="DELETE FROM Ke WHERE MaKe=?";
        XJdbc.update(sql, MaKe);
    }
    
    public List<Ke> selectAll(){
        String sql="SELECT * FROM Ke";
        return selectBySql(sql);
    }
    
    public Ke selectById(String MaKe){
        String sql="SELECT * FROM Ke WHERE MaKe = ?";
        List<Ke> list = selectBySql(sql, MaKe);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    public List<Ke> selectBySql(String sql, Object...args){
        List<Ke> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    Ke entity=new Ke();
                    //maHD, thoiGian, maKH, dungDiem, tongTien, htThanhToan, maNV
                    entity.setMaKe(rs.getString("MaKe"));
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
}
