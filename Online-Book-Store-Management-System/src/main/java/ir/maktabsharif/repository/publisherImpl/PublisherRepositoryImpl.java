package ir.maktabsharif.repository.publisherImpl;

import ir.maktabsharif.exception.PublisherNotFoundException;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class PublisherRepositoryImpl implements PublisherGenericRepository {
    @Override
    public Long save(Publishers publishers) {
        return HibernateConnection.InTxReturn(em -> {
        em.persist(publishers);
        return publishers.getId();
        });
    }

    @Override
    public Optional<Publishers> findById(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        return Optional.ofNullable(em.find(Publishers.class,aLong));
    }

    @Override
    public Optional<Publishers> update(Publishers publishers) {
        return Optional.ofNullable(HibernateConnection.InTxReturn(em -> {
            Publishers publishers1 = em.find(Publishers.class,publishers.getId());

            publishers1.setPublisherName(publishers.getPublisherName());
            publishers1.setBooks(publishers.getBooks());
            return publishers1;

        }));
    }

    @Override
    public Long delete(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        Publishers publishers = em.find(Publishers.class,aLong);
        if (publishers != null){
            em.remove(publishers);
            return aLong;
        }
        throw new PublisherNotFoundException("publisher not founded");
    }
}
