import java.time.LocalDateTime;
import java.util.UUID;

public class Recurso {

    private UUID id;
    private String titulo;
    private String descripcion;
    private String url;
    private TipoRecurso tipo;
    private String comentario;
    private EstadoRecurso estado;
    private UUID creadoPorUsuarioId;
    private UUID aprobadoPorUsuarioId;
    private UUID revisadoPorUsuarioId;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Recurso() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        this.estado = EstadoRecurso.BORRADOR;
    }

    public void publicar() {
        this.estado = EstadoRecurso.PUBLICADO;
        this.updatedAt = LocalDateTime.now();
    }

    public void archivar() {
        this.estado = EstadoRecurso.ARCHIVADO;
        this.updatedAt = LocalDateTime.now();
    }

    public void actualizar(String cambios) {
        this.comentario = cambios;
        this.updatedAt = LocalDateTime.now();
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public TipoRecurso getTipo() { return tipo; }
    public void setTipo(TipoRecurso tipo) { this.tipo = tipo; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public EstadoRecurso getEstado() { return estado; }
    public void setEstado(EstadoRecurso estado) { this.estado = estado; }

    public UUID getCreadoPorUsuarioId() { return creadoPorUsuarioId; }
    public void setCreadoPorUsuarioId(UUID creadoPorUsuarioId) { this.creadoPorUsuarioId = creadoPorUsuarioId; }

    public UUID getAprobadoPorUsuarioId() { return aprobadoPorUsuarioId; }
    public void setAprobadoPorUsuarioId(UUID aprobadoPorUsuarioId) { this.aprobadoPorUsuarioId = aprobadoPorUsuarioId; }

    public UUID getRevisadoPorUsuarioId() { return revisadoPorUsuarioId; }
    public void setRevisadoPorUsuarioId(UUID revisadoPorUsuarioId) { this.revisadoPorUsuarioId = revisadoPorUsuarioId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
