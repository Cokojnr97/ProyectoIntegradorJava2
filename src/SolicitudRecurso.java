import java.time.LocalDateTime;
import java.util.UUID;

public class SolicitudRecurso {

    private UUID id;
    private TipoSolicitud tipoSolicitud;
    private EstadoSolicitud estado;
    private String payloadJson;
    private UUID solicitadoPorUsuarioId;
    private UUID aprobadoPorUsuarioId;
    private UUID recursoObjetivoId;
    private LocalDateTime createdAt;
    private LocalDateTime reviewedAt;

    public SolicitudRecurso() {
        this.createdAt = LocalDateTime.now();
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    public void enviar() {
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    public void aprobar(UUID adminId) {
        this.estado = EstadoSolicitud.APROBADA;
        this.aprobadoPorUsuarioId = adminId;
        this.reviewedAt = LocalDateTime.now();
    }

    public void rechazar(UUID adminId) {
        this.estado = EstadoSolicitud.RECHAZADA;
        this.aprobadoPorUsuarioId = adminId;
        this.reviewedAt = LocalDateTime.now();
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public TipoSolicitud getTipoSolicitud() { return tipoSolicitud; }
    public void setTipoSolicitud(TipoSolicitud tipoSolicitud) { this.tipoSolicitud = tipoSolicitud; }

    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }

    public String getPayloadJson() { return payloadJson; }
    public void setPayloadJson(String payloadJson) { this.payloadJson = payloadJson; }

    public UUID getSolicitadoPorUsuarioId() { return solicitadoPorUsuarioId; }
    public void setSolicitadoPorUsuarioId(UUID solicitadoPorUsuarioId) { this.solicitadoPorUsuarioId = solicitadoPorUsuarioId; }

    public UUID getAprobadoPorUsuarioId() { return aprobadoPorUsuarioId; }
    public void setAprobadoPorUsuarioId(UUID aprobadoPorUsuarioId) { this.aprobadoPorUsuarioId = aprobadoPorUsuarioId; }

    public UUID getRecursoObjetivoId() { return recursoObjetivoId; }
    public void setRecursoObjetivoId(UUID recursoObjetivoId) { this.recursoObjetivoId = recursoObjetivoId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }
}
