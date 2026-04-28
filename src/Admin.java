public class Admin extends Usuario {

    public Admin() {
        setRol(RolUsuario.ADMIN);
        setEstado(EstadoUsuario.ACTIVE);
    }

    public Admin(String nombre, String email, String passwordHash) {
        this();
        setNombre(nombre);
        setEmail(email);
        setPasswordHash(passwordHash);
    }

    public void agregarRecurso(Recurso recurso) {
        System.out.println("Recurso registrado por admin: " + recurso.getTitulo());
    }

    public void aprobarSolicitud(SolicitudRecurso solicitud) {
        solicitud.aprobar(getId());
    }

    public void rechazarSolicitud(SolicitudRecurso solicitud) {
        solicitud.rechazar(getId());
    }

    public void gestionarPlataforma() {
        System.out.println("Gestionando plataforma");
    }

    public void gestionarUsuarios() {
        System.out.println("Gestionando usuarios");
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú de administrador");
    }
}