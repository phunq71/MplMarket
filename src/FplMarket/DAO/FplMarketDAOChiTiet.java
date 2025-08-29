/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.DAO;

import java.util.List;

/**
 *
 * @author Lenovo
 */
abstract public class FplMarketDAOChiTiet<EntityType, KeyType> {
    abstract protected List<EntityType> selectBySql(String sql, Object...args);
    abstract public List<EntityType> selectAll();
    abstract public EntityType selectById(KeyType id1, KeyType id2);
    abstract public  void insert(EntityType entity);
    abstract public void update(EntityType entity);
    abstract public void delete(KeyType id1, KeyType id2);
}
