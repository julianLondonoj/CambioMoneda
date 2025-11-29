package apimonedas.apimonedas.apimonedas.controladores;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import apimonedas.apimonedas.apimonedas.entidades.Pais;
import apimonedas.apimonedas.apimonedas.interfaces.IPaisServicio;

@RestController
@RequestMapping("/paises")
@CrossOrigin(origins = "*")
public class PaisControlador {
    
    @Autowired
    private IPaisServicio paisServicio;
    
    @GetMapping("/listar")
    public ResponseEntity<List<Pais>> listar() {
        List<Pais> paises = paisServicio.listar();
        return new ResponseEntity<>(paises, HttpStatus.OK);
    }
    
    @PostMapping("/crear")
    public ResponseEntity<Pais> crear(@RequestBody Pais pais) {
        Pais nuevoPais = paisServicio.crear(pais);
        return new ResponseEntity<>(nuevoPais, HttpStatus.CREATED);
    }
    
    @PutMapping("/editar/{id}")
    public ResponseEntity<Pais> editar(@PathVariable Integer id, @RequestBody Pais pais) {
        Optional<Pais> paisExistente = paisServicio.buscarPorId(id);
        if (paisExistente.isPresent()) {
            pais.setId(id);
            Pais paisActualizado = paisServicio.actualizar(pais);
            return new ResponseEntity<>(paisActualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        Optional<Pais> paisExistente = paisServicio.buscarPorId(id);
        if (paisExistente.isPresent()) {
            paisServicio.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Pais> buscarPorId(@PathVariable Integer id) {
        Optional<Pais> pais = paisServicio.buscarPorId(id);
        return pais.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                   .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
