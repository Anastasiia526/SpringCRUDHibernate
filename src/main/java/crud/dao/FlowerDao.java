package crud.dao;


import crud.models.Flower;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class FlowerDao {

    private final SessionFactory sessionFactory;

    @Autowired
    public FlowerDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Transactional(readOnly = true)
    public List<Flower> index(){
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("SELECT f FROM Flower f", Flower.class)
                .getResultList();
    }

    @Transactional
    public void save(Flower flower) {
        Session session = sessionFactory.getCurrentSession();
        session.save(flower);
    }

    @Transactional(readOnly = true)
    public Flower show(Integer id){
        Session session = sessionFactory.getCurrentSession();
        return session.get(Flower.class, id);
    }

@Transactional
public Flower update(Integer id, Flower flowerUpdated){
        Session session = sessionFactory.getCurrentSession();
        Flower flower = session.get(Flower.class, id);
        flower.setName(flowerUpdated.getName());
        flower.setLatinName(flowerUpdated.getLatinName());
        flower.setType(flowerUpdated.getType());
        flower.setRoom(flowerUpdated.getRoom());
        flower.setHealthStatus(flowerUpdated.getHealthStatus());
        return flower;
}

@Transactional
public void delete(Integer id){
        Session session = sessionFactory.getCurrentSession();
        session.remove(session.get(Flower.class, id));
}


}
