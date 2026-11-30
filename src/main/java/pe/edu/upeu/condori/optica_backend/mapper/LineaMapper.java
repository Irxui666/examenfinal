package pe.edu.upeu.condori.optica_backend.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.condori.optica_backend.dto.LineaResponse;
import pe.edu.upeu.condori.optica_backend.entity.Linea;

@Component
public class LineaMapper {
    public LineaResponse toResponse(Linea linea) {
        return new LineaResponse(linea.getId(), linea.getNombre(), linea.getActivo());
    }
}
