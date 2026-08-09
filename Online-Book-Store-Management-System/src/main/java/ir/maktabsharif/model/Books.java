package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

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

    public Books(String title, String ISBN, BigDecimal price, Publishers publishers) {
        this.title = title;
        this.ISBN = ISBN;
        this.price = price;
        this.publishers = publishers;
    }

    public Books() {

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<Authors> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Authors> authors) {
        this.authors = authors;
    }

    public Publishers getPublishers() {
        return publishers;
    }

    public void setPublishers(Publishers publishers) {
        this.publishers = publishers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Books books = (Books) o;
        return Objects.equals(title, books.title) && Objects.equals(ISBN, books.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, ISBN);
    }

    @Override
    public String toString() {
        return "Books{" +
                "title='" + title + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", price=" + price +
                ", authors=" + authors +
                ", publishers=" + publishers +
                '}';
    }
}
