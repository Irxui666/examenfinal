package pe.edu.upeu.condori.optica_backend.service.service;

import pe.edu.upeu.condori.optica_backend.dto.MonturaRequest;
import pe.edu.upeu.condori.optica_backend.dto.MonturaResponse;

import java.util.List;

public interface MonturaService {
    List<MonturaResponse> listar(Long lineaId);
    List<MonturaResponse> stockBajo(int minimo);
    MonturaResponse obtener(Long id);
    MonturaResponse registrar(MonturaRequest request);
    MonturaResponse editar(Long id, MonturaRequest request);
    void darDeBaja(Long id);
}
