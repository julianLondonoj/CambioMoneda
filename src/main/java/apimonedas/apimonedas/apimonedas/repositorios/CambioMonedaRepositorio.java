package apimonedas.apimonedas.apimonedas.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import apimonedas.apimonedas.apimonedas.entidades.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Integer> {
    
    @Query("SELECT c FROM CambioMoneda c WHERE c.moneda.id = :idMoneda AND c.fecha BETWEEN :desde AND :hasta ORDER BY c.fecha")
    List<CambioMoneda> findByMonedaIdAndFechaBetween(
        @Param("idMoneda") Integer idMoneda,
        @Param("desde") LocalDate desde,
        @Param("hasta") LocalDate hasta
    );
}
