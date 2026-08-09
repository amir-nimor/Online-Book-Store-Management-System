package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Authors extends BaseModel<Long> {
    private String fullName;
    private String phonNumber;

    @OneToOne
    @JoinColumn(
            name = "profile_id",
            unique = true
    )
    private Profile profile;

    @ManyToMany(mappedBy = "authors")
    private List<Books> books;

}
