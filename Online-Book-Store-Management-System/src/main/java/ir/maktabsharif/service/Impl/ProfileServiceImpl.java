package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.AuthorNotFoundException;
import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.exception.HibernateConnectionException;
import ir.maktabsharif.exception.ProfileNotFoundException;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.repository.profileImpl.ProfileRepositoryImpl;
import ir.maktabsharif.repository.publisherImpl.PublisherRepositoryImpl;
import ir.maktabsharif.service.GenericService;

import java.util.Optional;

public class ProfileServiceImpl implements GenericService<Profile, Long> {

    private ProfileRepositoryImpl profileRepository;

    public ProfileServiceImpl() {
        profileRepository = new ProfileRepositoryImpl();
    }


    private void validation(Profile profile) {
        if (profile.getEmail().isBlank()) throw new BusinusException("profile email is empty");
        if (profile.getAuthors() == null) throw new BusinusException("profile author is empty");
    }


    @Override
    public Long save(Profile profile) {
        try {
            validation(profile);
            return profileRepository.save(profile);
        } catch (BusinusException | HibernateConnectionException e) {
            throw new BusinusException("Profile operation save is failed!");
        }
    }

    @Override
    public Optional<Profile> update(Profile profile) {
        try {
            validation(profile);
            return profileRepository.update(profile);
        } catch (BusinusException | HibernateConnectionException e) {
            throw new BusinusException("Profile operation update is failed!");
        }
    }

    @Override
    public void delete(Long aLong) {
        try {
            profileRepository.delete(aLong);
            System.out.println("Profile id "+aLong+" deleted");
        }catch (ProfileNotFoundException | HibernateConnectionException e){
            throw new BusinusException("Profile operation delete is failed!");
        }
    }

    @Override
    public Profile findByID(Long aLong) {
        try {
            Profile profile = profileRepository.findById(aLong).get();
            if (profile != null){
                return profile;
            }
            throw new BusinusException("Profile not founded");
        }catch (BusinusException | HibernateConnectionException e){
            throw new BusinusException("Profile not founded ");
        }
    }
}
