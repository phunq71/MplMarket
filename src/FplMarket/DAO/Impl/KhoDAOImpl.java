/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO.Impl;

import FplMarket.DAO.FplMarketDAO;
import FplMarket.Utils.XJdbc;
import FplMarket.Entity.Kho;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KhoDAOImpl extends FplMarketDAO<Kho, String>{

    public void insert(Kho model){
        String sql="INSERT INTO Ke(MaKho, MoTa) VALUES (?, ?)";
        XJdbc.update(sql, 
                model.getMaKho(), 
                model.getMoTa());
    }
    
    public void update(Kho model){
        String sql="UPDATE Kho SET MoTa = ? where MaKho = ?";
        XJdbc.update(sql, 
                model.getMaKho(), 
                model.getMoTa());
    }
    
    public void delete(String MaKho){
        String sql="DELETE FROM Ke WHERE MaKho=?";
        XJdbc.update(sql, MaKho);
    }
    
    public List<Kho> selectAll(){
        String sql="SELECT * FROM Kho";
        return selectBySql(sql);
    }
    
    public Kho selectById(String MaKho){
        String sql="SELECT * FROM Kho WHERE MaKho = ?";
        List<Kho> list = selectBySql(sql, MaKho);
        return list.size() > 0 ? list.get(0) : null;
    }
    
    protected List<Kho> selectBySql(String sql, Object...args){
        List<Kho> list=new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJdbc.query(sql, args);
                while(rs.next()){
                    Kho entity=new Kho();
                    entity.setMaKho(rs.getString("MaKho"));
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

