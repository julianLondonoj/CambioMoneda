package apimonedas.apimonedas.apimonedas.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "pais", indexes = {
    @Index(name = "ixPais", columnList = "pais", unique = true)
})
public class Pais {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "pais", nullable = false, length = 50)
    private String pais;
    
    @Column(name = "codigoalfa2", nullable = false, length = 5)
    private String codigoAlfa2;
    
    @Column(name = "codigoalfa3", nullable = false, length = 5)
    private String codigoAlfa3;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmoneda", nullable = false,
                foreignKey = @ForeignKey(name = "fkPais_IdMoneda"))
    @JsonBackReference("moneda-paises")
    private Moneda moneda;
    
    @Lob
    @Column(name = "mapa")
    private byte[] mapa;
    
    @Lob
    @Column(name = "bandera")
    private byte[] bandera;
    
    // Constructores
    public Pais() {
    }
    
    public Pais(String pais, String codigoAlfa2, String codigoAlfa3, Moneda moneda) {
        this.pais = pais;
        this.codigoAlfa2 = codigoAlfa2;
        this.codigoAlfa3 = codigoAlfa3;
        this.moneda = moneda;
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getPais() {
        return pais;
    }
    
    public void setPais(String pais) {
        this.pais = pais;
    }
    
    public String getCodigoAlfa2() {
        return codigoAlfa2;
    }
    
    public void setCodigoAlfa2(String codigoAlfa2) {
        this.codigoAlfa2 = codigoAlfa2;
    }
    
    public String getCodigoAlfa3() {
        return codigoAlfa3;
    }
    
    public void setCodigoAlfa3(String codigoAlfa3) {
        this.codigoAlfa3 = codigoAlfa3;
    }
    
    public Moneda getMoneda() {
        return moneda;
    }
    
    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }
    
    public byte[] getMapa() {
        return mapa;
    }
    
    public void setMapa(byte[] mapa) {
        this.mapa = mapa;
    }
    
    public byte[] getBandera() {
        return bandera;
    }
    
    public void setBandera(byte[] bandera) {
        this.bandera = bandera;
    }
}
