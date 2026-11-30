package pe.edu.upeu.condori.optica_backend.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.condori.optica_backend.dto.MonturaRequest;
import pe.edu.upeu.condori.optica_backend.dto.MonturaResponse;
import pe.edu.upeu.condori.optica_backend.entity.Linea;
import pe.edu.upeu.condori.optica_backend.entity.Montura;
import pe.edu.upeu.condori.optica_backend.exception.ParametroInvalidoException;
import pe.edu.upeu.condori.optica_backend.exception.RecursoNoEncontradoException;
import pe.edu.upeu.condori.optica_backend.exception.ReglaNegocioException;
import pe.edu.upeu.condori.optica_backend.mapper.MonturaMapper;
import pe.edu.upeu.condori.optica_backend.repository.LineaRepository;
import pe.edu.upeu.condori.optica_backend.repository.MonturaRepository;
import pe.edu.upeu.condori.optica_backend.service.service.MonturaService;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class MonturaServiceImpl implements MonturaService {
    private static final Logger LOG = LoggerFactory.getLogger(MonturaServiceImpl.class);
    private final LineaRepository linea;
    private final MonturaRepository montura1;
    private final MonturaMapper mapper;
    public MonturaServiceImpl(LineaRepository linea,  MonturaRepository montura1, MonturaMapper mapper) {
        this.linea = linea;
        this.montura1 = montura1;
        this.mapper = mapper;
    }

    @Override
    public List<MonturaResponse> listar(Long lineaId) {
        List<Montura> encontrados;
        if (lineaId == null) {
            encontrados = montura1.findAll(Sort.by("id"));
        }else{
            encontrados = montura1.findByLineaIdOrderByIdAsc(lineaId);
        }
        List<MonturaResponse> respuesta = new ArrayList<>();
        for (Montura montura : encontrados) {
            respuesta.add(mapper.toResponse(montura));
        }
        return respuesta;
    }

    @Override
    public List<MonturaResponse> stockBajo(int minimo) {
        if (minimo<1 || minimo>100){
            throw new ParametroInvalidoException("El minimo debe estar entre 1 y 100");
        }
        List<Montura> encontrados = montura1.findByActivoTrueAndStockLessThanOrderByStockAscIdAsc((long) minimo);
        List<MonturaResponse> respuesta = new ArrayList<>();
        for (Montura montura : encontrados) {
            respuesta.add(mapper.toResponse(montura));
        }
        return respuesta;
    }

    @Override
    public MonturaResponse obtener(Long id) {
        Montura montura = buscar(id);
        return mapper.toResponse(montura);
    }

    @Override
    @Transactional
    public MonturaResponse registrar(MonturaRequest request) {
        validarCodigo(request.getCodigo(), null);
        if (!request.getActivo()) {
            validarBaja(request.getModelo(), request.getStock());
        }
        Montura montura = new Montura();
        mapper.copiar(request, montura, lineaActiva(request.getLineaId()));
        Montura montura2 = montura1.saveAndFlush(montura);
        LOG.info("Montura registrada: id={}, codigo={}", montura2.getId(), montura2.getCodigo());
        return mapper.toResponse(montura2);
    }

    @Override
    @Transactional
    public MonturaResponse editar(Long id, MonturaRequest request) {
        Montura montura = buscar(id);
        validarCodigo(request.getCodigo(), id);
        if (!request.getActivo()) {
            validarBaja(request.getModelo(), request.getStock());
        }
        mapper.copiar(request, montura, lineaActiva(request.getLineaId()));
        Montura guardado = montura1.saveAndFlush(montura);
        LOG.info("Producto editado: id={}, codigo={}", guardado.getId(), guardado.getCodigo());
        return mapper.toResponse(guardado);
    }

    @Override
    @Transactional
    public void darDeBaja(Long id) {
        Montura montura = buscar(id);
        validarBaja(montura.getModelo(), montura.getStock());
        montura.setActivo(false);
        montura1.saveAndFlush(montura);
    }

    private void validarBaja(String nombre, Long stock){
        if (stock>0 ) throw new ReglaNegocioException("No se puede dar de baja"+nombre+": aun tiene"+stock+"unidades");
    }

    private Montura buscar(Long id){
        return montura1.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Montura no en contrado con ID: "+ id));
    }
    private Linea lineaActiva(Long id) {
        Linea linea1 = linea.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria no encontrada con ID: "+ id));
        if (!linea1.getActivo()) throw new ReglaNegocioException("La categoria debe estar activa");
        return linea1;
    }
    private void validarCodigo(String codigo, Long id){
        boolean existe;
        if (id == null){
            existe = montura1.existsByCodigo(codigo);
        } else{
            existe = montura1.existsByCodigoAndIdNot(codigo, id);
        }
        if (existe){
            throw new ReglaNegocioException("Ya existe una montura con el codigo" + codigo);
        }
    }
}
