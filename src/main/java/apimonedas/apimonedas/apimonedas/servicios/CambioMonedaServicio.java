package apimonedas.apimonedas.apimonedas.servicios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apimonedas.apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.apimonedas.interfaces.ICambioMonedaServicio;
import apimonedas.apimonedas.apimonedas.repositorios.CambioMonedaRepositorio;

@Service
@Transactional
public class CambioMonedaServicio implements ICambioMonedaServicio {
    
    @Autowired
    private CambioMonedaRepositorio cambioMonedaRepositorio;
    
    @Override
    public List<CambioMoneda> listar() {
        return cambioMonedaRepositorio.findAll();
    }
    
    @Override
    public CambioMoneda crear(CambioMoneda cambioMoneda) {
        return cambioMonedaRepositorio.save(cambioMoneda);
    }
    
    @Override
    public CambioMoneda actualizar(CambioMoneda cambioMoneda) {
        return cambioMonedaRepositorio.save(cambioMoneda);
    }
    
    @Override
    public void eliminar(Integer id) {
        cambioMonedaRepositorio.deleteById(id);
    }
    
    @Override
    public Optional<CambioMoneda> buscarPorId(Integer id) {
        return cambioMonedaRepositorio.findById(id);
    }
    
    @Override
    public List<CambioMoneda> listarPorPeriodo(Integer idMoneda, LocalDate desde, LocalDate hasta) {
        return cambioMonedaRepositorio.findByMonedaIdAndFechaBetween(idMoneda, desde, hasta);
    }
}
