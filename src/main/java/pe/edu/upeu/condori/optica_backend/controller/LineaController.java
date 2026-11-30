package pe.edu.upeu.condori.optica_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.upeu.condori.optica_backend.dto.LineaResponse;
import pe.edu.upeu.condori.optica_backend.service.service.LineaService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lineas")
public class LineaController {
    private final LineaService lineaService;
    public LineaController(LineaService lineaService) {
            this.lineaService = lineaService;
    }
    @GetMapping
    public List<LineaResponse> listar(){
        return lineaService.listarActivas();
    }
}
