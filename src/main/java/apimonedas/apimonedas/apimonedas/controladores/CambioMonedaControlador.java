package apimonedas.apimonedas.apimonedas.controladores;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import apimonedas.apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.apimonedas.interfaces.ICambioMonedaServicio;

@RestController
@RequestMapping("/cambiosmoneda")
@CrossOrigin(origins = "*")
public class CambioMonedaControlador {
    
    @Autowired
    private ICambioMonedaServicio cambioMonedaServicio;
    
    @GetMapping("/listar")
    public ResponseEntity<List<CambioMoneda>> listar() {
        List<CambioMoneda> cambios = cambioMonedaServicio.listar();
        return new ResponseEntity<>(cambios, HttpStatus.OK);
    }
    
    @PostMapping("/crear")
    public ResponseEntity<CambioMoneda> crear(@RequestBody CambioMoneda cambioMoneda) {
        CambioMoneda nuevoCambio = cambioMonedaServicio.crear(cambioMoneda);
        return new ResponseEntity<>(nuevoCambio, HttpStatus.CREATED);
    }
    
    @PutMapping("/editar/{id}")
    public ResponseEntity<CambioMoneda> editar(@PathVariable Integer id, @RequestBody CambioMoneda cambioMoneda) {
        Optional<CambioMoneda> cambioExistente = cambioMonedaServicio.buscarPorId(id);
        if (cambioExistente.isPresent()) {
            cambioMoneda.setId(id);
            CambioMoneda cambioActualizado = cambioMonedaServicio.actualizar(cambioMoneda);
            return new ResponseEntity<>(cambioActualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        Optional<CambioMoneda> cambioExistente = cambioMonedaServicio.buscarPorId(id);
        if (cambioExistente.isPresent()) {
            cambioMonedaServicio.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/buscar/{id}")
    public ResponseEntity<CambioMoneda> buscarPorId(@PathVariable Integer id) {
        Optional<CambioMoneda> cambio = cambioMonedaServicio.buscarPorId(id);
        return cambio.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                     .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/listarporperiodo")
    public ResponseEntity<List<CambioMoneda>> listarPorPeriodo(
            @RequestParam Integer id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        List<CambioMoneda> cambios = cambioMonedaServicio.listarPorPeriodo(id, desde, hasta);
        return new ResponseEntity<>(cambios, HttpStatus.OK);
    }
}
