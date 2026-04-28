import java.time.LocalDateTime;
import java.util.UUID;

public class Usuario {

    private UUID id;
    private String nombre;
    private String email;
    private String passwordHash;
    private EstadoUsuario estado;
    private RolUsuario rol;
    private LocalDateTime createdAt;

    public Usuario() {
        this.createdAt = LocalDateTime.now();
    }

    public Usuario(UUID id, String nombre, String email, String passwordHash,
                   EstadoUsuario estado, RolUsuario rol, LocalDateTime createdAt) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.passwordHash = passwordHash;
        this.estado = estado;
        this.rol = rol;
        this.createdAt = createdAt;
    }

    public void login(String email, String password) {
        System.out.println(nombre + " inició sesión");
    }

    public void logout() {
        System.out.println(nombre + " cerró sesión");
    }

    public void mostrarMenu() {
        System.out.println("Menú no definido para " + nombre);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public EstadoUsuario getEstado() {
        return estado;
    }

    public void setEstado(EstadoUsuario estado) {
        this.estado = estado;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setRol(RolUsuario rol) {
        this.rol = rol;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

