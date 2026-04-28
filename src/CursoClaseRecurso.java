import java.util.UUID;

public class CursoClaseRecurso {

    private UUID cursoClaseId;
    private UUID recursoId;

    public CursoClaseRecurso() {
    }

    public CursoClaseRecurso(UUID cursoClaseId, UUID recursoId) {
        this.cursoClaseId = cursoClaseId;
        this.recursoId = recursoId;
    }

    public UUID getCursoClaseId() {
        return cursoClaseId;
    }

    public void setCursoClaseId(UUID cursoClaseId) {
        this.cursoClaseId = cursoClaseId;
    }

    public UUID getRecursoId() {
        return recursoId;
    }

    public void setRecursoId(UUID recursoId) {
        this.recursoId = recursoId;
    }
}