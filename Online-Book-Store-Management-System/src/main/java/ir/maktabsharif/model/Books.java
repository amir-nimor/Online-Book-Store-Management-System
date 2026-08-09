package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class Books extends BaseModel<Long> {
    private String title;
    private String ISBN;
    private BigDecimal price;

    @ManyToMany
    private List<Authors> authors;

    @ManyToOne
    @JoinColumn(name = "publishers_id")
    private Publishers publishers;

}
