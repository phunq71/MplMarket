package FplMarket.DAO;

import java.util.List;

abstract public class FplMarketDAO<EntityType, KeyType> {
    abstract protected List<EntityType> selectBySql(String sql, Object...args);
    abstract public List<EntityType> selectAll();
    abstract public EntityType selectById(KeyType id);
    abstract public  void insert(EntityType entity);
    abstract public void update(EntityType entity);
    abstract public void delete(KeyType id);
}