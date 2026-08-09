package ir.maktabsharif.repository.profileImpl;

import ir.maktabsharif.exception.ProfileNotFoundException;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;
import org.hibernate.jpa.internal.HintsCollector;

import java.util.Objects;
import java.util.Optional;

public class ProfileRepositoryImpl implements ProfileGenericRepositoey{
    @Override
    public Long save(Profile profile) {
        return HibernateConnection.InTxReturn(em -> {
            em.persist(profile);
            return profile.getId();
        });
    }

    @Override
    public Optional<Profile> findById(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        return Optional.ofNullable(em.find(Profile.class,aLong));
    }

    @Override
    public Optional<Profile> update(Profile profile) {
        return Optional.ofNullable(HibernateConnection.InTxReturn(em -> {
            Profile profile1 = em.find(Profile.class,profile.getId());

            profile1.setAuthors(profile.getAuthors());
            profile1.setBiography(profile.getBiography());
            profile1.setEmail(profile.getEmail());

            return profile1;
        }));
    }

    @Override
    public Long delete(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        Profile profile = em.find(Profile.class,aLong);
        if (profile != null){
            em.remove(profile);
            return aLong;
        }
        throw new ProfileNotFoundException("Profile not found");
    }
}
