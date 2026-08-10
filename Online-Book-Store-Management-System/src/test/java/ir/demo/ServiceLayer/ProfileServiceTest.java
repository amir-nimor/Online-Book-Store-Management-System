package ir.demo.ServiceLayer;

import ir.maktabsharif.model.Authors;
import ir.maktabsharif.model.Books;
import ir.maktabsharif.model.Profile;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.service.Impl.ProfileServiceImpl;
import ir.maktabsharif.service.Impl.PublisherServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProfileServiceTest {

    @BeforeAll
    static void start() {
        System.out.println("تست شروع شد");
    }

    ProfileServiceImpl profileService;

    @BeforeEach
    void setUp(){
        profileService = new ProfileServiceImpl();
    }


    @Test
    public void validation(){
        Profile profile = new Profile("amr",null);

        assertThrows(Exception.class,() -> profileService.validation(profile));

    }

    @Test
    public void save(){
        Profile profile = new Profile("amr","null");

        assertEquals(1L,profileService.save(profile));
    }

    @Test
    public void update(){
        Profile profile = new Profile("amr","null");

        assertEquals(1L,profileService.save(profile));

        profile.setBiography("ali");

        assertEquals("ali",profileService.update(profile).get().getBiography());

    }

    @Test
    public void findByID(){
        Profile profile = new Profile("amr","null");
        profileService.save(profile);

        assertEquals("amr",profileService.findByID(profile.getId()).getBiography());
    }

    @Test
    public void deleted(){
        Profile profile = new Profile("amr","null");
        profileService.save(profile);

        assertEquals(1L,profileService.delete(profile.getId()));
    }

}
