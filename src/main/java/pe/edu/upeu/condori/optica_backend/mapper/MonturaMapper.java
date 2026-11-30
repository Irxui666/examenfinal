package pe.edu.upeu.condori.optica_backend.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.condori.optica_backend.dto.MonturaRequest;
import pe.edu.upeu.condori.optica_backend.dto.MonturaResponse;
import pe.edu.upeu.condori.optica_backend.entity.Linea;
import pe.edu.upeu.condori.optica_backend.entity.Montura;

@Component
public class MonturaMapper {
    public void copiar(MonturaRequest request, Montura montura, Linea linea) {
        montura.setCodigo(request.getCodigo());
        montura.setModelo(request.getModelo());
        montura.setMaterial(request.getMaterial());
        montura.setPrecio(request.getPrecio());
        montura.setStock(request.getStock());
        montura.setLinea(linea);
        montura.setActivo(request.getActivo());
    }
    public MonturaResponse toResponse(Montura p){
        return new MonturaResponse(p.getId(), p.getCodigo(), p.getModelo(), p.getMaterial(), p.getPrecio(), p.getStock(), p.getActivo(), p.getLinea().getId(), p.getLinea().getNombre());
    }
}
