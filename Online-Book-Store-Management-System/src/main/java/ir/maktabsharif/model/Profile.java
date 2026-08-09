package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

@Entity
public class Profile extends BaseModel<Long> {
    private String biography;
    @Column(nullable = false,unique = true)
    private String email;

    @OneToOne
    private Authors authors;

}
