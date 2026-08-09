package ir.maktabsharif.model;

import ir.maktabsharif.model.basemodel.BaseModel;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Profile extends BaseModel<Long> {
    private String biography;
    @Column(nullable = false,unique = true)
    private String email;

    @OneToOne
    private Authors authors;

    public Profile(String biography, String email, Authors authors) {
        this.biography = biography;
        this.email = email;
        this.authors = authors;
    }

    public Profile(String biography, String email) {
        this.biography = biography;
        this.email = email;
    }

    public Profile() {

    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Authors getAuthors() {
        return authors;
    }

    public void setAuthors(Authors authors) {
        this.authors = authors;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Profile profile = (Profile) o;
        return Objects.equals(email, profile.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }

    @Override
    public String toString() {
        return "Profile{" +
                "biography='" + biography + '\'' +
                ", email='" + email + '\'' +
                ", authors=" + authors +
                '}';
    }
}
