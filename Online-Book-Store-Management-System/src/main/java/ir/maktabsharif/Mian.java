package ir.maktabsharif;

import ir.maktabsharif.model.Authors;
import ir.maktabsharif.model.Books;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.service.Impl.AuthorServiceImpl;
import ir.maktabsharif.service.Impl.BookServiceImpl;
import ir.maktabsharif.service.Impl.ProfileServiceImpl;
import ir.maktabsharif.service.Impl.PublisherServiceImpl;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class Mian {
    public static void main(String[] args) {
        BookServiceImpl bookService = new BookServiceImpl();
        AuthorServiceImpl authorService = new AuthorServiceImpl();
        PublisherServiceImpl publisherService = new PublisherServiceImpl();
        ProfileServiceImpl profileService = new ProfileServiceImpl();

        //Create the required entities:
        //o At least 3 authors
        //o Their profiles
        //o 2 publisher
        //o 4 books

        Profile profile1 = new Profile("ali","asdfg@gmail.com");
        Authors authors1 = new Authors("amir","6546",profile1);
        profile1.setAuthors(authors1);


        Profile profile2 = new Profile("javad","fdryj@gmail.com");
        Authors authors2 = new Authors("abas","7867836",profile2);
        profile2.setAuthors(authors2);


        Profile profile3 = new Profile("max","eos;rie@gmail.com");
        Authors authors3 = new Authors("saeid","7896783",profile3);
        profile3.setAuthors(authors3);


        authorService.save(authors1);
        authorService.save(authors2);
        authorService.save(authors3);


        //========================================


        Publishers publisher1 = new Publishers("Penguin Random House");
        Publishers publisher2 = new Publishers("HarperCollins");

        Books books1 = new Books("Java Programming", "JA001", new BigDecimal("120"), publisher1);
        Books books2 = new Books("Effective Java", "JA002", new BigDecimal("180"), publisher1);
        Books books3 = new Books("Clean Code", "CC001", new BigDecimal("150"), publisher2);
        Books books4 = new Books("Spring in Action", "SP001", new BigDecimal("200"), publisher2);


//        List<Books> books = Arrays.asList(books2,books1);


        publisherService.save(publisher1);
        publisherService.save(publisher2);

        bookService.save(books1);
        bookService.save(books2);
        bookService.save(books3);
        bookService.save(books4);


        //====================================

        authors1.setBooks(List.of(books1,books2));
        authors2.setBooks(List.of(books3,books4));

        //=======================================

        List<Authors> authors = Arrays.asList(authors1,authors2);
        books1.setAuthors(authors);
        bookService.update(books1);

        //=====================================


        System.out.println("Book id you want title = "+bookService.findByID(1L).getTitle());

        books1.setPrice(new BigDecimal(2685));
        bookService.update(books1);


        //============================================

        bookService.delete(1L);


        //=======================
        System.out.println();

        System.out.println(books3);
        System.out.println(publisher2);
        System.out.println(authors1);
        System.out.println(profile1);


    }
}
