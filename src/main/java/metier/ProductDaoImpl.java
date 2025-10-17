package metier;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public boolean create(Product o) {
        sessionFactory.getCurrentSession().save(o);
        return true;
    }

    public boolean delete(Product o) {
        sessionFactory.getCurrentSession().delete(o);
        return true;
    }

    public boolean update(Product o) {
        sessionFactory.getCurrentSession().update(o);
        return true;
    }

    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    public List<Product> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Product").list();
    }

}
