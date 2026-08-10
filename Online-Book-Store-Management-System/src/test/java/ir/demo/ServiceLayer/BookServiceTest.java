package ir.demo.ServiceLayer;

import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.model.Authors;
import ir.maktabsharif.model.Books;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.service.Impl.AuthorServiceImpl;
import ir.maktabsharif.service.Impl.BookServiceImpl;
import ir.maktabsharif.service.Impl.PublisherServiceImpl;
import org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.XsiNilLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BookServiceTest {

    BookServiceImpl bookService;

    @BeforeAll
    static void start() {
        System.out.println("تست شروع شد");
    }

    @BeforeEach
    void setUp(){
        bookService = new BookServiceImpl();
    }


    @Test
    public void validation(){
        Publishers publishers = new Publishers("alihi=oseini");
        Books books = new Books("java","rth",null,publishers);


//        assertThrows(Exception.class,() -> bookService.validation(books));
//        assertThrows(Exception.class,() -> bookService.validation(books));
        assertThrows(Exception.class,() -> bookService.validation(books));

    }


    @Test
    public void save(){
        Publishers publishers = new Publishers("alihi=oseini");
        PublisherServiceImpl publisherService = new PublisherServiceImpl();
        publisherService.save(publishers);

        Books books = new Books("java","rth",new BigDecimal(250),publishers);

        assertEquals(1L,bookService.save(books));
    }

    @Test
    public void update(){
        Publishers publishers = new Publishers("alihi=oseini");
        PublisherServiceImpl publisherService = new PublisherServiceImpl();
        publisherService.save(publishers);
        Books books = new Books("java","rth",new BigDecimal(250),publishers);
        bookService.save(books);

        books.setTitle("change");

        assertEquals("change",bookService.update(books).get().getTitle());

    }


    @Test
    public void findByID(){
        Publishers publishers = new Publishers("alihi=oseini");
        PublisherServiceImpl publisherService = new PublisherServiceImpl();
        publisherService.save(publishers);
        Books books = new Books("java","rth",new BigDecimal(250),publishers);
        bookService.save(books);


        assertEquals("java",bookService.findByID(1L).getTitle());
    }


    @Test
    public void deleted(){
        Publishers publishers = new Publishers("alihi=oseini");
        PublisherServiceImpl publisherService = new PublisherServiceImpl();
        publisherService.save(publishers);
        Books books = new Books("java","rth",new BigDecimal(250),publishers);
        bookService.save(books);

        assertEquals(1L,bookService.delete(books.getId()));
    }

}
