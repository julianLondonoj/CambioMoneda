package apimonedas.apimonedas.apimonedas.interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import apimonedas.apimonedas.apimonedas.entidades.CambioMoneda;

public interface ICambioMonedaServicio {
    
    List<CambioMoneda> listar();
    
    CambioMoneda crear(CambioMoneda cambioMoneda);
    
    CambioMoneda actualizar(CambioMoneda cambioMoneda);
    
    void eliminar(Integer id);
    
    Optional<CambioMoneda> buscarPorId(Integer id);
    
    List<CambioMoneda> listarPorPeriodo(Integer idMoneda, LocalDate desde, LocalDate hasta);
}
