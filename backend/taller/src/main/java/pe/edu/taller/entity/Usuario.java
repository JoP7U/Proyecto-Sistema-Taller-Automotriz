package pe.edu.taller.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Edger explicito: el login lee el rol fuera de una transaccion
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "rol_id")
    private  Rol rol;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 120)
    private String correo;

    //NOTA: usar Bcryp
    @Column(nullable = false, length = 100)
    private String passwordHash;

    @Column(nullable = false)
    private boolean activo = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    void alCrear(){
        creadoEn = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Rol getRol() {
        return rol;
    }
    public void setRol(Rol rol) { this.rol = rol; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombreN) { this.nombre = nombreN; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correoN) { this.correo = correoN; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHN) { this.passwordHash = passwordHN; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activoN) { this.activo = activoN; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}
