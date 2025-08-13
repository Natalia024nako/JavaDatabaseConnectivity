package Hibernate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movies")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "title")
    private String title;
    @Column(name = "genre")
    private String genre;
    @Column(name = "yearOfRelease")
    private int year;
    @Column(name = "rating")
    private int rating;

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", year=" + year +
                ", rationg=" + rating +
                '}';
    }

    public void setTitle(String perraleNgaEKaluara) {
    }

    public void setGenre(String comedy) {
    }

    public void setYear(int i) {
    }

    public void setRating(int i) {
    }
}