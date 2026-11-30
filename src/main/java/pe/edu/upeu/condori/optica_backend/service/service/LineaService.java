package pe.edu.upeu.condori.optica_backend.service.service;

import pe.edu.upeu.condori.optica_backend.dto.LineaResponse;

import java.util.List;

public interface LineaService {
    List<LineaResponse> listarActivas();
}
