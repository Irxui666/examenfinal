package pe.edu.upeu.condori.optica_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.condori.optica_backend.entity.Linea;

import java.util.List;

public interface LineaRepository extends JpaRepository<Linea, Long> {
    List<Linea> findByActivoTrueOrderByNombreAsc();
}
