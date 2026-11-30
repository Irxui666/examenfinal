package pe.edu.upeu.condori.optica_backend.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.condori.optica_backend.dto.MonturaRequest;
import pe.edu.upeu.condori.optica_backend.dto.MonturaResponse;
import pe.edu.upeu.condori.optica_backend.service.service.MonturaService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/monturas")
public class MonturaController {
    private final MonturaService monturaService;
    public MonturaController(MonturaService monturaService){
        this.monturaService = monturaService;
    }

    @GetMapping
    public List<MonturaResponse> listar(@RequestParam(name = "lineaId", required = false) Long lineaId){
        return monturaService.listar(lineaId);
    }

    @GetMapping("/stock-bajo")
    public List<MonturaResponse> stockBajo(@RequestParam(defaultValue = "10") int minimo){
        return monturaService.stockBajo(minimo);
    }
    @GetMapping("/{id}")
    public MonturaResponse obtener(@PathVariable Long id){
        return monturaService.obtener(id);
    }
    @PostMapping
    public ResponseEntity<MonturaResponse> registrar(@Valid @RequestBody MonturaRequest request){
        MonturaResponse creado = monturaService.registrar(request);
        return ResponseEntity.created(URI.create("/api/v1/productos/"+creado.getId())).body(creado);
    }
    @PutMapping("/{id}")
    public MonturaResponse editar(@PathVariable Long id, @Valid @RequestBody MonturaRequest request){
        return monturaService.editar(id, request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> darDeBaja(@PathVariable Long id){
        monturaService.darDeBaja(id);
        return ResponseEntity.noContent().build();
    }
}
