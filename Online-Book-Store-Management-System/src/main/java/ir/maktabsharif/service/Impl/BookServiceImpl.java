package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.AuthorNotFoundException;
import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.exception.HibernateConnectionException;
import ir.maktabsharif.model.Books;
import ir.maktabsharif.repository.bookImpl.BookRepositoryImpl;
import ir.maktabsharif.service.GenericService;

import java.util.Optional;

public class BookServiceImpl implements GenericService<Books,Long> {

    private BookRepositoryImpl bookRepository;

    public BookServiceImpl(){
        bookRepository = new BookRepositoryImpl();
    }

    public void validation(Books books ){
        if (books.getISBN().isBlank())throw new BusinusException("book isbn is empty");
        if (books.getPrice()==null)throw new BusinusException("book price is empty");
    }

    @Override
    public Long save(Books books) {
        try {
            validation(books);
            return bookRepository.save(books);
        }catch (BusinusException | HibernateConnectionException e){
            e.printStackTrace();
            throw new BusinusException("Book operation save is failed");
        }
    }

    @Override
    public Optional<Books> update(Books books) {
        try {
            validation(books);
            return bookRepository.update(books);
        }catch (AuthorNotFoundException | HibernateConnectionException e){
            throw new BusinusException("Book operation update is failed!");
        }
    }

    @Override
    public Long delete(Long aLong) {
        try {
            bookRepository.delete(aLong);
            System.out.println("Book id "+aLong+" deleted");
            return aLong;
        }catch (BookNotFoundException | HibernateConnectionException e){
            throw new BusinusException("Book operation delete is failed!");
        }
    }

    @Override
    public Books findByID(Long aLong) {
        try {
            Books books = bookRepository.findById(aLong).get();
            return books;
        }catch (BookNotFoundException | HibernateConnectionException e){
            throw new BusinusException("Book operation findbyid is failed!");
        }
    }
}
