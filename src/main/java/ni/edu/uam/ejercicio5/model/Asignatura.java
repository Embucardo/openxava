package ni.edu.uam.ejercicio5.model;

import javax.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Getter @Setter
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private Integer creditos;

    @ManyToOne
    private Profesor profesor;
}