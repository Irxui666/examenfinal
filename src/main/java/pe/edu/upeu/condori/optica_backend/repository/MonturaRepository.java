package pe.edu.upeu.condori.optica_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.condori.optica_backend.entity.Montura;

import java.util.List;

public interface MonturaRepository extends JpaRepository<Montura, Long> {
    boolean existsByCodigo(String codigo);
    boolean existsByCodigoAndIdNot(String codigo, Long id);
    List<Montura> findByLineaIdOrderByIdAsc(Long lineaId);
    List<Montura> findByActivoTrueAndStockLessThanOrderByStockAscIdAsc(Long minimo);
}
