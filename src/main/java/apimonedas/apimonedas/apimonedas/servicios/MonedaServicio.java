package apimonedas.apimonedas.apimonedas.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apimonedas.apimonedas.apimonedas.entidades.Moneda;
import apimonedas.apimonedas.apimonedas.interfaces.IMonedaServicio;
import apimonedas.apimonedas.apimonedas.repositorios.MonedaRepositorio;

@Service
@Transactional
public class MonedaServicio implements IMonedaServicio {
    
    @Autowired
    private MonedaRepositorio monedaRepositorio;
    
    @Override
    public List<Moneda> listar() {
        return monedaRepositorio.findAll();
    }
    
    @Override
    public Moneda crear(Moneda moneda) {
        return monedaRepositorio.save(moneda);
    }
    
    @Override
    public Moneda actualizar(Moneda moneda) {
        return monedaRepositorio.save(moneda);
    }
    
    @Override
    public void eliminar(Integer id) {
        monedaRepositorio.deleteById(id);
    }
    
    @Override
    public Optional<Moneda> buscarPorId(Integer id) {
        return monedaRepositorio.findById(id);
    }
    
    @Override
    public Optional<Moneda> buscarPorSigla(String sigla) {
        return monedaRepositorio.findBySigla(sigla);
    }
}
