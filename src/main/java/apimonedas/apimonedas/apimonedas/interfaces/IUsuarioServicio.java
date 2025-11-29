package apimonedas.apimonedas.apimonedas.interfaces;

import java.util.List;
import java.util.Optional;

import apimonedas.apimonedas.apimonedas.entidades.Usuario;

public interface IUsuarioServicio {
    
    List<Usuario> listar();
    
    Usuario crear(Usuario usuario);
    
    Usuario actualizar(Usuario usuario);
    
    void eliminar(Integer id);
    
    Optional<Usuario> buscarPorId(Integer id);
}
