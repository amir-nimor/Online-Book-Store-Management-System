package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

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

    public Authors(String fullName, String phonNumber, Profile profile) {
        this.fullName = fullName;
        this.phonNumber = phonNumber;
        this.profile = profile;
    }

    public Authors() {

    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhonNumber() {
        return phonNumber;
    }

    public void setPhonNumber(String phonNumber) {
        this.phonNumber = phonNumber;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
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
        Authors authors = (Authors) o;
        return Objects.equals(fullName, authors.fullName) && Objects.equals(profile, authors.profile);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, profile);
    }

    @Override
    public String toString() {
        return "Authors{" +
                "fullName='" + fullName + '\'' +
                ", phonNumber='" + phonNumber + '\'' +
                ", profile=" + profile +
                ", books=" + books +
                '}';
    }
}
