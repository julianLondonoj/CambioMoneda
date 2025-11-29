package apimonedas.apimonedas.apimonedas.servicios;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apimonedas.apimonedas.apimonedas.entidades.Usuario;
import apimonedas.apimonedas.apimonedas.interfaces.IUsuarioServicio;
import apimonedas.apimonedas.apimonedas.repositorios.UsuarioRepositorio;

@Service
@Transactional
public class UsuarioServicio implements IUsuarioServicio {
    
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    
    @Override
    public List<Usuario> listar() {
        return usuarioRepositorio.findAll();
    }
    
    @Override
    public Usuario crear(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }
    
    @Override
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }
    
    @Override
    public void eliminar(Integer id) {
        usuarioRepositorio.deleteById(id);
    }
    
    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return usuarioRepositorio.findById(id);
    }
}
