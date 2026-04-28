public class Main {
    public static void main(String[] args) {

    Admin admin = new Admin("Admin", "admin@demo.com", "hash-demo");
    Docente docente = new Docente("Docente", "docente@demo.com", "hash-demo");

        System.out.println("=== USUARIOS ===");
        admin.gestionarUsuarios();
        docente.verRecursos("gramática");

        System.out.println("---------------------");

        Recurso recurso = new Recurso();

        recurso.setTitulo("English Grammar Basics");
        recurso.setDescripcion("Curso básico de gramática en inglés");
        recurso.setUrl("www.englishcourse.com");
        recurso.setTipo(TipoRecurso.VIDEO);
        recurso.setEstado(EstadoRecurso.BORRADOR);
        recurso.publicar();

        System.out.println("=== RECURSO ===");
        System.out.println(recurso.getTitulo() + " -> " + recurso.getEstado());

        System.out.println("---------------------");

        SolicitudRecurso solicitud = new SolicitudRecurso();
        solicitud.setTipoSolicitud(TipoSolicitud.CREAR);
        solicitud.setEstado(EstadoSolicitud.PENDIENTE);
        solicitud.setPayloadJson("{\"titulo\":\"Recurso de pronunciación\"}");
        solicitud.enviar();

        System.out.println("=== SOLICITUD ===");
        System.out.println(solicitud.getTipoSolicitud() + " -> " + solicitud.getEstado());

        System.out.println("---------------------");

        CursoClase curso = new CursoClase();
        curso.setNombre("Nivel básico");
        curso.setDescripcion("Curso introductorio");
        curso.setOrden(1);

        System.out.println("Sistema de Academia funcionando con " + curso.getNombre());
    }
}

