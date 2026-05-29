package ni.edu.uam.ejercicio5.model;

import javax.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter @Setter
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @ManyToOne
    private Estudiante estudiante;

    @ManyToOne
    private Asignatura asignatura;
}