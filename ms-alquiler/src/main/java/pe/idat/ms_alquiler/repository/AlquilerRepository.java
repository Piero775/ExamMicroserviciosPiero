package pe.idat.ms_alquiler.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.idat.ms_alquiler.model.Alquiler;

public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {
}