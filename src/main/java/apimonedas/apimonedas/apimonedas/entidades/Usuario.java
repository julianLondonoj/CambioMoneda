package apimonedas.apimonedas.apimonedas.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario", indexes = {
    @Index(name = "ixUsuario_Usuario", columnList = "usuario", unique = true)
})
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "usuario", nullable = false, length = 100, unique = true)
    private String usuario;
    
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "clave", nullable = false, length = 100)
    private String clave;
    
    @Column(name = "activo", nullable = false, columnDefinition = "boolean default true")
    private Boolean activo = true;
    
    @Lob
    @Column(name = "foto")
    private byte[] foto;
    
    @Column(name = "roles", length = 100)
    private String roles;
    
    // Constructores
    public Usuario() {
    }
    
    public Usuario(String usuario, String nombre, String clave) {
        this.usuario = usuario;
        this.nombre = nombre;
        this.clave = clave;
        this.activo = true;
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getClave() {
        return clave;
    }
    
    public void setClave(String clave) {
        this.clave = clave;
    }
    
    public Boolean getActivo() {
        return activo;
    }
    
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
    
    public byte[] getFoto() {
        return foto;
    }
    
    public void setFoto(byte[] foto) {
        this.foto = foto;
    }
    
    public String getRoles() {
        return roles;
    }
    
    public void setRoles(String roles) {
        this.roles = roles;
    }
}
