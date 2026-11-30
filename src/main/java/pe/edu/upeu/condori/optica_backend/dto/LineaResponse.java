package pe.edu.upeu.condori.optica_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class LineaResponse {
    private Long id;
    private String nombre;
    private Boolean activo;
}
