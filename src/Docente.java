public class Docente extends Usuario {

    public Docente() {
        setRol(RolUsuario.DOCENTE);
        setEstado(EstadoUsuario.ACTIVE);
    }

    public Docente(String nombre, String email, String passwordHash) {
        this();
        setNombre(nombre);
        setEmail(email);
        setPasswordHash(passwordHash);
    }

    public void verRecursos(String filtro) {
        System.out.println("Buscando recursos con filtro: " + filtro);
    }

    public void solicitarAltaRecurso(Recurso recurso) {
        System.out.println("Solicitando alta del recurso: " + recurso.getTitulo());
    }

    public void solicitarActualizacionRecurso(Recurso recurso, String cambios) {
        System.out.println("Solicitando actualización de " + recurso.getTitulo() + ": " + cambios);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú de docente");
    }
}

