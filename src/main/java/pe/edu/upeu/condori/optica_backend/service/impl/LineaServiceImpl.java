package pe.edu.upeu.condori.optica_backend.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.condori.optica_backend.dto.LineaResponse;
import pe.edu.upeu.condori.optica_backend.mapper.LineaMapper;
import pe.edu.upeu.condori.optica_backend.repository.LineaRepository;
import pe.edu.upeu.condori.optica_backend.service.service.LineaService;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class LineaServiceImpl implements LineaService {
    private final LineaRepository lineaRepository;
    private final LineaMapper lineaMapper;

    public LineaServiceImpl(LineaRepository lineaRepository, LineaMapper lineaMapper) {
        this.lineaMapper = lineaMapper;
        this.lineaRepository = lineaRepository;
    }

    @Override
    public List<LineaResponse> listarActivas() {
        return lineaRepository.findByActivoTrueOrderByNombreAsc().stream()
                .map(lineaMapper::toResponse).toList();
    }
}
