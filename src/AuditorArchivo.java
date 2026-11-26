public class AuditorArchivo implements ObservadorAuditoria {
    private String bitacora = "";

    public void registrarEvento(String evento) {
        bitacora = bitacora + evento + "\n";
        System.out.println("[AUDITORIA ARCHIVO] Guardado en bitácora: " + evento);
    }
}