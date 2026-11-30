package pe.edu.upeu.condori.optica_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lineas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Linea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 60)
    private String nombre;
    @Column(nullable = false)
    private Boolean activo;
}
