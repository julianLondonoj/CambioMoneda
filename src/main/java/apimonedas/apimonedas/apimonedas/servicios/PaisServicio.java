package apimonedas.apimonedas.apimonedas.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apimonedas.apimonedas.apimonedas.entidades.Pais;
import apimonedas.apimonedas.apimonedas.interfaces.IPaisServicio;
import apimonedas.apimonedas.apimonedas.repositorios.PaisRepositorio;

@Service
@Transactional
public class PaisServicio implements IPaisServicio {
    
    @Autowired
    private PaisRepositorio paisRepositorio;
    
    @Override
    public List<Pais> listar() {
        return paisRepositorio.findAll();
    }
    
    @Override
    public Pais crear(Pais pais) {
        return paisRepositorio.save(pais);
    }
    
    @Override
    public Pais actualizar(Pais pais) {
        return paisRepositorio.save(pais);
    }
    
    @Override
    public void eliminar(Integer id) {
        paisRepositorio.deleteById(id);
    }
    
    @Override
    public Optional<Pais> buscarPorId(Integer id) {
        return paisRepositorio.findById(id);
    }
}
