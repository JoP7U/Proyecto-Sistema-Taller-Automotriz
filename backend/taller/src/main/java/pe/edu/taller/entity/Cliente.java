package pe.edu.taller.entity;
// esta clase es  primero en crearse
import java.time.LocalDateTime;


import jakarta.persistence.*;
import pe.edu.taller.enums.TipoDocumento;


@Entity 
@Table(name = "cliente")
public class Cliente {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 10) 
  private TipoDocumento tipoDocumento;

  // la validacion en para diferentes tipos de documentos se hara en ClienteService
  @Column(nullable = false, unique = true, length = 15)
  private String numeroDocumento;

  @Column(nullable = false, length = 120)
  private String nombres;

  @Column(length = 15)
  private String telefono;

  @Column(length = 120)
  private String correo;

  @Column(length = 200)
  private String direccion;

  @Column(nullable = false, updatable = false)
  private LocalDateTime creadoEn;

  @PrePersist
  void alCrear(){
    creadoEn = LocalDateTime.now();
  }


  public Long getId() { return id; }
  public TipoDocumento getTipoDocumento() { return tipoDocumento; }
  public void setTipoDocumento(TipoDocumento tipoDoc) { this.tipoDocumento = tipoDoc; }
  public String getNumeroDocumento() { return numeroDocumento; }
  public void setNumeroDocumento(String numDoc) { this.numeroDocumento = numDoc; }
  public String getNombres() { return nombres; }
  public void setNombres(String nombres) { this.nombres = nombres; }
  public String getTelefono() { return telefono; }
  public void setTelefono(String telefono) { this.telefono = telefono; }
  public String getCorreo() { return correo; }
  public void setCorreo(String correo) { this.correo = correo; }
  public String getDireccion() { return direccion; }
  public void setDireccion(String direccion) { this.direccion = direccion; }
  public LocalDateTime getCreadoEn() {return creadoEn;}

}
