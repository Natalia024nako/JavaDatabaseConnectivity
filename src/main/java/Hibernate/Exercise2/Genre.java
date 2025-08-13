package Hibernate.Exercise2;


import Hibernate.Movie;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@Entity(name = "genres")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = "movies")
@ToString(exclude = "movies")

public abstract class Genre implements Entity {

    private String name;

    @OneToMany
    @JoinColumn(name = "genre_id")
    private List<Movie> movies;
}
