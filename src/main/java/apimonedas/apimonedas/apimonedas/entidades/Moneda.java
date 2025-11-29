package apimonedas.apimonedas.apimonedas.entidades;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "moneda", indexes = {
    @Index(name = "ixMoneda", columnList = "moneda", unique = true)
})
public class Moneda {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "moneda", nullable = false, length = 100)
    private String moneda;
    
    @Column(name = "sigla", nullable = false, length = 5)
    private String sigla;
    
    @Column(name = "simbolo", length = 5)
    private String simbolo;
    
    @Column(name = "emisor", length = 100)
    private String emisor;
    
    @Lob
    @Column(name = "imagen")
    private byte[] imagen;
    
    @OneToMany(mappedBy = "moneda", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("moneda-cambios")
    private List<CambioMoneda> cambios;
    
    @OneToMany(mappedBy = "moneda", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("moneda-paises")
    private List<Pais> paises;
    
    // Constructores
    public Moneda() {
    }
    
    public Moneda(String moneda, String sigla) {
        this.moneda = moneda;
        this.sigla = sigla;
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getMoneda() {
        return moneda;
    }
    
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    
    public String getSigla() {
        return sigla;
    }
    
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
    
    public String getSimbolo() {
        return simbolo;
    }
    
    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }
    
    public String getEmisor() {
        return emisor;
    }
    
    public void setEmisor(String emisor) {
        this.emisor = emisor;
    }
    
    public byte[] getImagen() {
        return imagen;
    }
    
    public void setImagen(byte[] imagen) {
        this.imagen = imagen;
    }
    
    public List<CambioMoneda> getCambios() {
        return cambios;
    }
    
    public void setCambios(List<CambioMoneda> cambios) {
        this.cambios = cambios;
    }
    
    public List<Pais> getPaises() {
        return paises;
    }
    
    public void setPaises(List<Pais> paises) {
        this.paises = paises;
    }
}
