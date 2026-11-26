Ejercicio 3 - Registro Automático de Auditoría por Consola

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para notificar operaciones sobre empleados (alta, modificación y baja) a módulos de auditoría por consola y archivo.
El programa cuenta con:
- Una interfaz ObservadorAuditoria con el método registrarEvento(String evento).
- Dos clases observadoras (AuditorConsola y AuditorArchivo) que registran los eventos recibidos.
- Una clase GestionEmpleados que gestiona la suscripción y desuscripción de auditores y notifica ante cada operación.

Luego, dentro del método main, se suscriben ambos auditores, se realizan operaciones de alta y modificación, se desuscribe el auditor de archivo y se realiza una baja.

Lógica utilizada

La lógica del programa consiste en:
- Definir una interfaz común ObservadorAuditoria para desacoplar las operaciones de empleados de los mecanismos de registro.
- Permitir suscribir y desuscribir auditores en cualquier momento dentro de GestionEmpleados.
- Notificar automáticamente a los auditores activos cuando ocurre un alta, modificación o baja.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[AUDITORIA CONSOLA] ALTA de empleado: Ana
[AUDITORIA ARCHIVO] Guardado en bitácora: ALTA de empleado: Ana
[AUDITORIA CONSOLA] MODIFICACION de empleado: Ana
[AUDITORIA ARCHIVO] Guardado en bitácora: MODIFICACION de empleado: Ana
[AUDITORIA CONSOLA] BAJA de empleado: Ana

Captura de pantalla

<img width="688" height="189" alt="image" src="https://github.com/user-attachments/assets/cbb71303-e3de-4cba-8d99-47e9fc7602f3" />
