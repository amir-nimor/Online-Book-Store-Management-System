package ir.demo.ServiceLayer;

import ir.maktabsharif.exception.BusinusException;
import ir.maktabsharif.model.Authors;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.service.Impl.AuthorServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class AuthorServiceTest {

    @BeforeAll
    static void start() {
        System.out.println("تست شروع شد");
    }


    AuthorServiceImpl authorService;

    @BeforeEach
    void setUp() {
        authorService = new AuthorServiceImpl();
    }

    @Test
    public void validation() {

        Authors authors = new Authors("", "54+84", null);
        assertThrows(Exception.class, () -> authorService.validation(authors));

//        Profile profile = new Profile();
//        Authors authors1 = new Authors("","54+84",profile);
//        assertThrows(Exception.class,()-> authorService.validation(authors1));

    }

    @Test
    public void save() {
        Profile profile = new Profile();
        profile.setEmail("sdfgeth");
        Authors authors1 = new Authors("amir", "54+84", profile);
        profile.setAuthors(authors1);

        assertEquals(1, authorService.save(authors1));

    }

    @Test
    public void update() {
        Profile profile = new Profile();
        profile.setEmail("sdfgeth");
        Authors authors1 = new Authors("amir", "54+84", profile);
        authorService.save(authors1);


        authors1.setFullName("ali");

        assertEquals(1, authorService.update(authors1).get().getId());

//        assertEquals("ali",authorService.update(authors1).get().getFullName());

    }


    @Test
    public void findByID() {
        Profile profile = new Profile();
        profile.setEmail("sdfgeth");
        Authors authors1 = new Authors("amir", "54+84", profile);
        authorService.save(authors1);

        assertEquals("amir", authorService.findByID(1L).getFullName());
    }

    @Test
    public void deleted() {
        Profile profile = new Profile();
        profile.setEmail("sdfgeth");
        Authors authors1 = new Authors("amir", "54+84", profile);
        authorService.save(authors1);
        assertEquals(1L, authorService.delete(authors1.getId()));
    }


}
