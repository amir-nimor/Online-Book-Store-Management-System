package ir.maktabsharif.repository.authorImpl;

import ir.maktabsharif.exception.AuthorNotFoundException;
import ir.maktabsharif.model.Authors;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class AuthorRepositoryImpl implements AuthorGenericRepository{
    @Override
    public Long save(Authors authors) {
        return HibernateConnection.InTxReturn(em -> {
            em.persist(authors);
            return authors.getId();
        });
    }

    @Override
    public Optional<Authors> findById(Long aLong) {
        return Optional.ofNullable(HibernateConnection.InTxReturn(em -> {
            return em.find(Authors.class,aLong);
        }));
    }

    @Override
    public Optional<Authors> update(Authors authors) {
        return Optional.ofNullable(HibernateConnection.InTxReturn(em -> {
            Authors authors1 = em.find(Authors.class,authors.getId());
            Profile profile1 = em.find(Profile.class,authors.getProfile().getId());

            if (authors1 ==null || profile1 == null){
                return null;
            }


            profile1.setAuthors(authors.getProfile().getAuthors());
            profile1.setEmail(authors.getProfile().getEmail());
            profile1.setBiography(authors.getProfile().getBiography());

            //deatache exception becuse profile is in detach side and author in manage(author after find come in to
            // managed side )

            //and for this i find a profile becuse profile come to managed side line 31

            authors1.setBooks(authors.getBooks());
            authors1.setFullName(authors.getFullName());
            authors1.setProfile(profile1);
            authors1.setPhonNumber(authors.getPhonNumber());

            return authors1;
        }));
    }

    @Override
    public Long delete(Long aLong) {

        return HibernateConnection.InTxReturn(em -> {
            em.remove(em.find(Authors.class,aLong));
            return aLong;
        });
    }
}
