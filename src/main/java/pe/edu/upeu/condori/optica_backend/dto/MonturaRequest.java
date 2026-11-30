package pe.edu.upeu.condori.optica_backend.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class MonturaRequest {
    @NotBlank(message = "El codigo es obligatorio")
    @Size(

            max = 15,
            message = "El codigo debe ser entre 3 y 20 caracteres"
    )
    private String codigo;
    @NotBlank(message = "El modelo es obligatorio")
    @Size(

            max = 100,
            message = "El modelo debe ser entre 3 y 150 caracteres"
    )
    private String modelo;
    @NotBlank(message = "El material es obligatorio")
    @Pattern(
            regexp = "METAL|ACETATO|TITANIO|TR90",
            message = "El material debe ser METAL, ACETATO, TITANIO o TR90"
    )
    private String material;
    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(
            value = "0.0",
            message = "El precio debe ser mayor que cero"
    )
    private BigDecimal precio;
    @NotNull(message = "El stock es obligatorio")
    @Min(
            value = 0,
            message = "El stock no puede ser negativo"
    )
    private Long stock;
    @NotNull(message = "El estado es obligatorio")
    private Boolean activo;

    @NotNull(message = "La linea es obligatoria")
    @Positive(message = "El ID de la linea debe ser positivo")
    private Long lineaId;

    public void setCodigo(String codigo) {
        if (codigo != null) {
            codigo = codigo.trim();
        }
        this.codigo = codigo;
    }
    public void setNombre(String modelo) {
        if (modelo != null) {
            modelo = modelo.trim();
        }
        this.modelo = modelo;
    }
}
