package ir.maktabsharif.repository.bookImpl;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.model.Books;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class BookRepositoryImpl implements BookGenericRepository{
    @Override
    public Long save(Books books) {
        return HibernateConnection.InTxReturn(em -> {
            em.persist(books);
            return books.getId();
        });
    }

    @Override
    public Optional<Books> findById(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        return Optional.ofNullable(em.find(Books.class,aLong));
    }

    @Override
    public Optional<Books> update(Books books) {
        return Optional.ofNullable(HibernateConnection.InTxReturn(em -> {
            Books books1 = em.find(Books.class,books.getId());

            books1.setAuthors(books.getAuthors());
            books1.setISBN(books.getISBN());
            books1.setPrice(books.getPrice());
            books1.setPublishers(books.getPublishers());
            books1.setTitle(books.getTitle());

            return books1;
        }));
    }

    @Override
    public Long delete(Long aLong) {
        EntityManager em = HibernateConnection.getEm();
        Books books = em.find(Books.class,aLong);

        if (books != null){
            em.remove(books);
            return aLong;
        }
        throw new BookNotFoundException("Book not founded");
    }
}
