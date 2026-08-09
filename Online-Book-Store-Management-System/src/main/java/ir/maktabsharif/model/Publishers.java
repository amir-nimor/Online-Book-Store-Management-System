package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.Objects;

@Entity
public class Publishers extends BaseModel<Long> {
    private String publisherName;

    @OneToMany
    private List<Books> books;

    public Publishers(String publisherName, List<Books> books) {
        this.publisherName = publisherName;
        this.books = books;
    }

    public Publishers(String publisherName) {
        this.publisherName = publisherName;
    }

    public Publishers() {

    }

    public String getPublisherName() {
        return publisherName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    public List<Books> getBooks() {
        return books;
    }

    public void setBooks(List<Books> books) {
        this.books = books;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Publishers that = (Publishers) o;
        return Objects.equals(publisherName, that.publisherName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(publisherName);
    }

    @Override
    public String toString() {
        return "Publishers{" +
                "publisherName='" + publisherName + '\'' +
                ", books=" + books +
                '}';
    }
}
