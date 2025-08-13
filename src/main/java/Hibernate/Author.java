package Hibernate;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "author")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Author{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "surname")
    private String surnname;
    @Column(name = "yearOfBirth")
    private int yearOfBirth;

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surnname='" + surnname + '\'' +
                ", yearOfBirth=" + yearOfBirth +
                '}';
    }

    public void setName(String anna) {
    }

    public void setYearOfbirth(int i) {
    }

    public void setSurname(String wbcbnwjc) {

    }
}