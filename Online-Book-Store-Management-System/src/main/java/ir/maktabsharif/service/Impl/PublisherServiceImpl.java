package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.exception.HibernateConnectionException;
import ir.maktabsharif.exception.PublisherNotFoundException;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.repository.publisherImpl.PublisherRepositoryImpl;
import ir.maktabsharif.service.GenericService;

import java.util.Optional;

public class PublisherServiceImpl implements GenericService<Publishers,Long> {

    private PublisherRepositoryImpl publisherRepository;

    public PublisherServiceImpl(){
        publisherRepository = new PublisherRepositoryImpl();
    }

    public void validation(Publishers publishers){
        if (publishers.getPublisherName().isBlank())throw new BusinusException("publisher name is empty");
    }

    @Override
    public Long save(Publishers publishers) {
        try {
            validation(publishers);
            return publisherRepository.save(publishers);
        }catch (HibernateConnectionException | BusinusException e){
            throw new BusinusException("publisher operation save is failed");
        }

    }

    @Override
    public Optional<Publishers> update(Publishers publishers) {
        try {
            validation(publishers);
            return publisherRepository.update(publishers);
        }catch (HibernateConnectionException | BusinusException e){
            throw new BusinusException("publisher operation update is failed");
        }
    }

    @Override
    public Long delete(Long aLong) {

        try {
            publisherRepository.delete(aLong);
            System.out.println("publisher id "+aLong+" deleted ");
        }catch (HibernateConnectionException | PublisherNotFoundException e){
            throw new BusinusException("publisher operation delete is failed");
        }

        return aLong;
    }

    @Override
    public Publishers findByID(Long aLong) {
        try {
            Publishers publishers = publisherRepository.findById(aLong).get();
            if (publishers != null){
                return publishers;
            }
            throw new PublisherNotFoundException("Publisher not founded");
        }catch (PublisherNotFoundException e){
            throw new BusinusException("Publisher not Founded");
        }
    }
}
