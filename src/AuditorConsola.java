public class AuditorConsola implements ObservadorAuditoria {
    public void registrarEvento(String evento) {
        System.out.println("[AUDITORIA CONSOLA] " + evento);
    }
}