package pe.edu.upeu.condori.optica_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "monturas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Montura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "linea_id", nullable = false)
    private Linea linea;

    @Column(nullable = false, unique = true, length = 15)
    private String codigo;

    @Column(nullable = false, unique = true, length = 100)
    private String modelo;

    @Column(nullable = false, unique = true, length = 15)
    private String material;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false, precision = 10, scale = 0)
    private Long stock;

    @Column(nullable = false)
    private Boolean activo;
}
