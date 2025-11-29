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
import apimonedas.apimonedas.apimonedas.entidades.Moneda;
import apimonedas.apimonedas.apimonedas.interfaces.ICambioMonedaServicio;
import apimonedas.apimonedas.apimonedas.interfaces.IMonedaServicio;

@RestController
@RequestMapping("/monedas")
@CrossOrigin(origins = "*")
public class MonedaControlador {
    
    @Autowired
    private IMonedaServicio monedaServicio;
    
    @Autowired
    private ICambioMonedaServicio cambioMonedaServicio;
    
    @GetMapping("/listar")
    public ResponseEntity<List<Moneda>> listar() {
        List<Moneda> monedas = monedaServicio.listar();
        return new ResponseEntity<>(monedas, HttpStatus.OK);
    }
    
    @PostMapping("/crear")
    public ResponseEntity<Moneda> crear(@RequestBody Moneda moneda) {
        Moneda nuevaMoneda = monedaServicio.crear(moneda);
        return new ResponseEntity<>(nuevaMoneda, HttpStatus.CREATED);
    }
    
    @PutMapping("/editar/{id}")
    public ResponseEntity<Moneda> editar(@PathVariable Integer id, @RequestBody Moneda moneda) {
        Optional<Moneda> monedaExistente = monedaServicio.buscarPorId(id);
        if (monedaExistente.isPresent()) {
            moneda.setId(id);
            Moneda monedaActualizada = monedaServicio.actualizar(moneda);
            return new ResponseEntity<>(monedaActualizada, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        Optional<Moneda> monedaExistente = monedaServicio.buscarPorId(id);
        if (monedaExistente.isPresent()) {
            monedaServicio.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Moneda> buscarPorId(@PathVariable Integer id) {
        Optional<Moneda> moneda = monedaServicio.buscarPorId(id);
        return moneda.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                     .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/listarporperiodo")
    public ResponseEntity<List<CambioMoneda>> listarPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam String sigla) {
        
        Optional<Moneda> moneda = monedaServicio.buscarPorSigla(sigla);
        if (moneda.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        List<CambioMoneda> cambios = cambioMonedaServicio.listarPorPeriodo(moneda.get().getId(), desde, hasta);
        return new ResponseEntity<>(cambios, HttpStatus.OK);
    }
}
