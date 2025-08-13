package Hibernate.Exercise1.Entity;

import java.util.List;

public class main {
    public static void main(String[] args) {
        ActorRepository ar = new ActorRepository();
        Actor actor = new Actor();
        List<Actor> actorList;
        actor.setName("Jony");
        actor.setLastName("Smith");
        actor.setBirthday();
        ar.save(actor);
        actorList = ar.findAll();
        for(Actor a : actorList){
            System.out.println(a);
        }
    }

}