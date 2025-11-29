package apimonedas.apimonedas.apimonedas.interfaces;

import java.util.List;
import java.util.Optional;

import apimonedas.apimonedas.apimonedas.entidades.Pais;

public interface IPaisServicio {
    
    List<Pais> listar();
    
    Pais crear(Pais pais);
    
    Pais actualizar(Pais pais);
    
    void eliminar(Integer id);
    
    Optional<Pais> buscarPorId(Integer id);
}
