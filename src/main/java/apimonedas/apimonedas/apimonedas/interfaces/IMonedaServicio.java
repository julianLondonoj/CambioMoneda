package apimonedas.apimonedas.apimonedas.interfaces;

import java.util.List;
import java.util.Optional;

import apimonedas.apimonedas.apimonedas.entidades.Moneda;

public interface IMonedaServicio {
    
    List<Moneda> listar();
    
    Moneda crear(Moneda moneda);
    
    Moneda actualizar(Moneda moneda);
    
    void eliminar(Integer id);
    
    Optional<Moneda> buscarPorId(Integer id);
    
    Optional<Moneda> buscarPorSigla(String sigla);
}
