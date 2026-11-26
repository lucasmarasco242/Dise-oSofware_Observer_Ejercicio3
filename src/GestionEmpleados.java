public class GestionEmpleados {
    private ObservadorAuditoria[] auditores = new ObservadorAuditoria[10];
    private int cantidad = 0;

    public void suscribir(ObservadorAuditoria auditor) {
        if (auditor == null || cantidad >= auditores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (auditores[i] == auditor) {
                return;
            }
        }
        auditores[cantidad] = auditor;
        cantidad++;
    }

    public void desuscribir(ObservadorAuditoria auditor) {
        for (int i = 0; i < cantidad; i++) {
            if (auditores[i] == auditor) {
                for (int j = i; j < cantidad - 1; j++) {
                    auditores[j] = auditores[j + 1];
                }
                auditores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void altaEmpleado(String nombre) {
        notificar("ALTA de empleado: " + nombre);
    }

    public void modificarEmpleado(String nombre) {
        notificar("MODIFICACION de empleado: " + nombre);
    }

    public void bajaEmpleado(String nombre) {
        notificar("BAJA de empleado: " + nombre);
    }

    private void notificar(String evento) {
        for (int i = 0; i < cantidad; i++) {
            auditores[i].registrarEvento(evento);
        }
    }
}
