package ir.demo.ServiceLayer;

import ir.maktabsharif.model.Profile;
import ir.maktabsharif.model.Publishers;
import ir.maktabsharif.service.Impl.PublisherServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PublisherServiceTest {

    @BeforeAll
    static void start() {
        System.out.println("تست شروع شد");
    }

    PublisherServiceImpl publisherService;

    @BeforeEach
    void setUp(){
        publisherService = new PublisherServiceImpl();
    }


    @Test
    public void validation(){
        Publishers publishers = new Publishers(null);

        assertThrows(Exception.class,() -> publisherService.validation(publishers));
    }


    @Test
    public void save(){
        Publishers publishers = new Publishers("null");
        assertEquals(1L,publisherService.save(publishers));
    }

    @Test
    public void update(){
        Publishers publishers = new Publishers("null");
        assertEquals(1L,publisherService.save(publishers));

        publishers.setPublisherName("ali");

        assertEquals("ali",publisherService.update(publishers).get().getPublisherName());

    }


    @Test
    public void findByID(){
        Publishers publishers = new Publishers("ali");
        assertEquals(1L,publisherService.save(publishers));

        assertEquals("ali",publisherService.findByID(publishers.getId()).getPublisherName());
    }

    @Test
    public void deleted(){
        Publishers publishers = new Publishers("ali");
        assertEquals(1L,publisherService.save(publishers));

        assertEquals(1L,publisherService.delete(publishers.getId()));
    }
}
