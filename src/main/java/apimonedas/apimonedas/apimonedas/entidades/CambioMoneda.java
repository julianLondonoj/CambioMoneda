package apimonedas.apimonedas.apimonedas.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cambiomoneda", indexes = {
    @Index(name = "ixCambioMoneda", columnList = "idmoneda, fecha", unique = true)
})
public class CambioMoneda {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmoneda", nullable = false, 
                foreignKey = @ForeignKey(name = "fkCambioMoneda_IdMoneda"))
    @JsonBackReference("moneda-cambios")
    private Moneda moneda;
    
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
    
    @Column(name = "cambio", nullable = false)
    private Double cambio;
    
    // Constructores
    public CambioMoneda() {
    }
    
    public CambioMoneda(Moneda moneda, LocalDate fecha, Double cambio) {
        this.moneda = moneda;
        this.fecha = fecha;
        this.cambio = cambio;
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Moneda getMoneda() {
        return moneda;
    }
    
    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public Double getCambio() {
        return cambio;
    }
    
    public void setCambio(Double cambio) {
        this.cambio = cambio;
    }
}
