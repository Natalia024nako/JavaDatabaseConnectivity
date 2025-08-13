package Hibernate.Exercise2;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@MappedSuperclass

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entity {

    @Id
    @GeneratedValue
    private UUID id;
}
