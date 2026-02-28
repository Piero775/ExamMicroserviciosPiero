package pe.idat.ms_auto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.idat.ms_auto.model.Auto;

public interface AutoRepository extends JpaRepository<Auto, Long> {
}