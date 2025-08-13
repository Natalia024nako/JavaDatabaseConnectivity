package Hibernate;

import java.util.List;

public class main2 {
    public static void main(String[] args) {
        AuthorRepository ar = new AuthorRepository();
        Author author = new Author();
        List<Author> authorlist;
        author.setName("Anna");
        author.setSurname("wbcbnwjc");
        author.setYearOfbirth(2000);
        ar.save(author);
        ar.delete(author);
        authorlist = ar.findAll();
        for (Author a : authorlist) {
            System.out.println(a);
        }

    }
}