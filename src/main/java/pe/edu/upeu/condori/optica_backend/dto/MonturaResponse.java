package pe.edu.upeu.condori.optica_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class MonturaResponse {
    private Long id;
    private String codigo;
    private String modelo;
    private String material;
    private BigDecimal precio;
    private Long stock;
    private Boolean activo;
    private Long lineaId;
    private String lineaNombre;
}
