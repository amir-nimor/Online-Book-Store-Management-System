package ir.maktabsharif.util;

import ir.maktabsharif.exception.HibernateConnectionException;
import jakarta.persistence.*;

import java.util.function.Function;

public class HibernateConnection {
    private static final String PERSISTENCE_UNIT = "Book Store";

    private static EntityManagerFactory emf ;


    private static EntityManagerFactory getEmf(){
        if (emf == null){
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        return emf;
    }

    public static EntityManager getEm(){
        return getEmf().createEntityManager();
    }

    public static <T> T InTxReturn(Function<EntityManager,T> operation){
        EntityManager em = getEm();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T result = operation.apply(em);
            tx.commit();
            return result;
        }catch (PersistenceException e){
            tx.rollback();
            throw new HibernateConnectionException("connection failed "+e.getMessage());
        }finally {
            em.close();
        }
    }
}
