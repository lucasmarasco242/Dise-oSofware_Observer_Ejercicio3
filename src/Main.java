public class Main {
    public static void main(String[] args) {
        GestionEmpleados gestion = new GestionEmpleados();

        ObservadorAuditoria consola = new AuditorConsola();
        ObservadorAuditoria archivo = new AuditorArchivo();

        gestion.suscribir(consola);
        gestion.suscribir(archivo);

        gestion.altaEmpleado("Ana");
        gestion.modificarEmpleado("Ana");
        gestion.desuscribir(archivo);
        gestion.bajaEmpleado("Ana");
    }
}