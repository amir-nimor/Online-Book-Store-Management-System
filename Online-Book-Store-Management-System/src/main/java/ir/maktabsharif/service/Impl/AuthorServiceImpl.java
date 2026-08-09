package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.AuthorNotFoundException;
import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.exception.HibernateConnectionException;
import ir.maktabsharif.model.Authors;
import ir.maktabsharif.repository.authorImpl.AuthorRepositoryImpl;
import ir.maktabsharif.service.GenericService;

import java.util.Optional;

public class AuthorServiceImpl implements GenericService<Authors ,Long> {

    private AuthorRepositoryImpl authorRepository;

    public AuthorServiceImpl(){
        authorRepository = new AuthorRepositoryImpl();
    }

    private void validation(Authors authors){
        if (authors.getFullName().isBlank())throw new BusinusException("Author name is empty");
        if (authors.getProfile()==null)throw new BusinusException("Author profile is empty");
    }

    @Override
    public Long save(Authors authors) {
       try {
           validation(authors);
           return authorRepository.save(authors);
       }catch (BusinusException | HibernateConnectionException e){
           throw new BusinusException("Author operation save is failed!");
       }
    }

    @Override
    public Optional<Authors> update(Authors authors) {
        try {
            validation(authors);
            return authorRepository.update(authors);
        }catch (BusinusException | HibernateConnectionException e){
            throw new BusinusException("Author operation update is failed!");
        }
    }

    @Override
    public void delete(Long aLong) {
        try {
            authorRepository.delete(aLong);
            System.out.println("Author id "+aLong+" deleted ");
        }catch (AuthorNotFoundException | HibernateConnectionException e){
            throw new BusinusException("Author operation delete is failed!");
        }
    }

    @Override
    public Authors findByID(Long aLong) {
        try {
            Authors authors = authorRepository.findById(aLong).get();
            if (authors != null){
                return authors;
            }
            throw new AuthorNotFoundException("Author not founded");
        }catch (AuthorNotFoundException | HibernateConnectionException e ){
            throw new BusinusException("Author operation findbyid is failed!");
        }
    }
}
