import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = sc.nextLine().trim();
            if (!valor.isEmpty()) return valor;
            // INGRESE UN VALOR VALIDO
            System.out.println("Este campo no puede quedar vacio.");
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                // INGRESE UN VALOR VALIDO
                System.out.println("Error: escribe un numero entero valido.");
            }
        }
    }

    private static int leerEnteroMin(String mensaje, int minimo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo) return valor;
            // INGRESE UN VALOR VALIDO
            System.out.println("El valor minimo permitido es " + minimo + ".");
        }
    }

    private static double leerDoubleMin(String mensaje, double minimo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                double valor = Double.parseDouble(entrada);
                if (Double.isFinite(valor) && valor >= minimo) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Error: escribe un numero valido mayor o igual a " + minimo + ".");
        }
    }

    public static void main(String[] args) {
        // 1. Usuarios: maximo tres intentos
        String[] usuarios = {"admin", "lab1"};
        String[] passwords = {"1234", "abcd"};
        boolean accesoConcedido = false;
        int intentos = 0;

        while (intentos < 3 && !accesoConcedido) {
            System.out.print("Usuario: ");
            String user = sc.nextLine().trim();
            System.out.print("Contrasena: ");
            String pass = sc.nextLine();
            for (int i = 0; i < usuarios.length; i++) {
                if (usuarios[i].equals(user) && passwords[i].equals(pass)) {
                    accesoConcedido = true;
                    break;
                }
            }
            if (!accesoConcedido) {
                intentos++;
                // INGRESE UN VALOR VALIDO
                System.out.println("Datos incorrectos. Intentos usados: " + intentos + "/3\n");
            }
        }
        if (!accesoConcedido) {
            System.out.println("Acceso bloqueado por exceder los 3 intentos.");
            sc.close();
            return;
        }
        System.out.println("\n¡Bienvenido al Sistema de Laboratorio!\n");

        // 2. Inventario
        final int MAX_INV = 50;
        String[] clavesInv = new String[MAX_INV];
        String[] nombresInv = new String[MAX_INV];
        int[] cantidadesInv = new int[MAX_INV];
        double[] costosInv = new double[MAX_INV];
        int totalInv = 2;
        clavesInv[0] = "EQ01"; nombresInv[0] = "Laptop Dell"; cantidadesInv[0] = 10; costosInv[0] = 12000.0;
        clavesInv[1] = "CB02"; nombresInv[1] = "Cable HDMI"; cantidadesInv[1] = 15; costosInv[1] = 150.0;

        // 3. Prestamos
        final int MAX_MOV = 100;
        String[] matriculaPrest = new String[MAX_MOV];
        String[] clavePrest = new String[MAX_MOV];
        String[] nombrePrest = new String[MAX_MOV];
        int[] cantPrest = new int[MAX_MOV];
        int[] cantPendiente = new int[MAX_MOV];
        String[] fechaPrest = new String[MAX_MOV];
        int totalPrestamos = 0;
        int totalDevoluciones = 0;

        // 4. Reservaciones
        String[] diasSemana = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes"};
        String[] bloquesHora = {"7:00", "9:00", "11:00", "13:00"};
        String[][] reservaciones = new String[5][4];
        int totalReservaciones = 0;

        int opcion = 0;
        while (opcion != 9) {
            System.out.println("===== MENU LABORATORIO =====");
            System.out.println("1. Registrar material");
            System.out.println("2. Ver y buscar inventario");
            System.out.println("3. Registrar prestamo");
            System.out.println("4. Registrar devolucion");
            System.out.println("5. Reservar laboratorio (Lun-Vie)");
            System.out.println("6. Ver reservaciones (semana)");
            System.out.println("7. Ver estadisticas y costos");
            System.out.println("9. Salir");
            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1: {
                    if (totalInv >= MAX_INV) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Inventario lleno.\n");
                        break;
                    }
                    String claveNueva = leerTexto("Clave unica: ");
                    boolean repetida = false;
                    for (int i = 0; i < totalInv; i++) {
                        if (clavesInv[i].equalsIgnoreCase(claveNueva)) { repetida = true; break; }
                    }
                    if (repetida) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Error: esa clave ya existe.\n");
                        break;
                    }
                    String nombreNuevo = leerTexto("Nombre del equipo/material: ");
                    int cantNueva = leerEnteroMin("Cantidad disponible (minimo 0): ", 0);
                    double costoNuevo = leerDoubleMin("Costo unitario (minimo 0): $", 0);
                    clavesInv[totalInv] = claveNueva;
                    nombresInv[totalInv] = nombreNuevo;
                    cantidadesInv[totalInv] = cantNueva;
                    costosInv[totalInv] = costoNuevo;
                    totalInv++;
                    System.out.println("Material registrado con exito.\n");
                    break;
                }
                case 2: {
                    System.out.println("\n--- INVENTARIO ACTUAL ---");
                    for (int i = 0; i < totalInv; i++) {
                        System.out.printf("%d. [%s] %s | Disp: %d | Costo: $%.2f%n", i + 1, clavesInv[i], nombresInv[i], cantidadesInv[i], costosInv[i]);
                    }
                    System.out.print("\nBuscar por clave o nombre (Enter para omitir): ");
                    String buscar = sc.nextLine().trim().toLowerCase();
                    if (!buscar.isEmpty()) {
                        boolean encontrado = false;
                        for (int i = 0; i < totalInv; i++) {
                            if (clavesInv[i].toLowerCase().contains(buscar) || nombresInv[i].toLowerCase().contains(buscar)) {
                                System.out.printf("Encontrado -> [%s] %s | Disp: %d%n", clavesInv[i], nombresInv[i], cantidadesInv[i]);
                                encontrado = true;
                            }
                        }
                        if (!encontrado) System.out.println("No se encontro coincidencia.");
                    }
                    System.out.println();
                    break;
                }
                case 3: {
                    if (totalPrestamos >= MAX_MOV) {
                        System.out.println("Limite de prestamos alcanzado.\n");
                        break;
                    }
                    String mat = leerTexto("Matricula del alumno: ");
                    String clvP = leerTexto("Clave del material a prestar: ");
                    int posMat = -1;
                    for (int i = 0; i < totalInv; i++) {
                        if (clavesInv[i].equalsIgnoreCase(clvP)) { posMat = i; break; }
                    }
                    if (posMat == -1) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Material no encontrado.\n");
                        break;
                    }
                    int piezas = leerEnteroMin("Cantidad a prestar (1 a 3): ", 1);
                    if (piezas > 3) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Error: solo se pueden prestar de 1 a 3 piezas.\n");
                        break;
                    }
                    if (piezas > cantidadesInv[posMat]) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Error: no hay suficientes piezas disponibles.\n");
                        break;
                    }
                    String fecha = leerTexto("Fecha (ej. 10/12/2026): ");
                    cantidadesInv[posMat] -= piezas;
                    matriculaPrest[totalPrestamos] = mat;
                    clavePrest[totalPrestamos] = clavesInv[posMat];
                    nombrePrest[totalPrestamos] = nombresInv[posMat];
                    cantPrest[totalPrestamos] = piezas;
                    cantPendiente[totalPrestamos] = piezas;
                    fechaPrest[totalPrestamos] = fecha;
                    System.out.println("\n--- COMPROBANTE DE PRESTAMO #" + (totalPrestamos + 1) + " ---");
                    System.out.println("Alumno matricula: " + mat);
                    System.out.println("Material: " + nombresInv[posMat] + " (" + clavesInv[posMat] + ")");
                    System.out.println("Cantidad: " + piezas + " | Fecha: " + fecha);
                    System.out.println("-------------------------------------\n");
                    totalPrestamos++;
                    break;
                }
                case 4: {
                    if (totalPrestamos == 0) {
                        System.out.println("No hay prestamos registrados.\n");
                        break;
                    }
                    boolean hayPendientes = false;
                    System.out.println("\n--- PRESTAMOS CON PENDIENTES ---");
                    for (int i = 0; i < totalPrestamos; i++) {
                        if (cantPendiente[i] > 0) {
                            System.out.println("ID " + i + " | Matricula: " + matriculaPrest[i] + " | Material: " + nombrePrest[i] + " | Pendientes: " + cantPendiente[i]);
                            hayPendientes = true;
                        }
                    }
                    if (!hayPendientes) {
                        System.out.println("No hay piezas pendientes de devolucion.\n");
                        break;
                    }
                    int idDev = leerEntero("Ingresa el ID del prestamo a devolver: ");
                    if (idDev < 0 || idDev >= totalPrestamos || cantPendiente[idDev] == 0) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("ID invalido o ya devuelto.\n");
                        break;
                    }
                    int cantDev = leerEnteroMin("Cuantas piezas devuelve: ", 1);
                    if (cantDev > cantPendiente[idDev]) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Cantidad invalida. Maximo pendiente: " + cantPendiente[idDev] + "\n");
                        break;
                    }
                    cantPendiente[idDev] -= cantDev;
                    for (int i = 0; i < totalInv; i++) {
                        if (clavesInv[i].equals(clavePrest[idDev])) { cantidadesInv[i] += cantDev; break; }
                    }
                    totalDevoluciones++;
                    System.out.println("Devolucion registrada y existencias actualizadas.\n");
                    break;
                }
                case 5: {
                    int d = leerEntero("Dia (0=Lun, 1=Mar, 2=Mie, 3=Jue, 4=Vie): ");
                    int b = leerEntero("Bloque (0=7:00, 1=9:00, 2=11:00, 3=13:00): ");
                    if (d < 0 || d > 4 || b < 0 || b > 3) {
                        // INGRESE UN VALOR VALIDO
                        System.out.println("Dia o bloque fuera de rango.\n");
                    } else if (reservaciones[d][b] != null) {
                        System.out.println("Ese horario ya esta ocupado por: " + reservaciones[d][b] + "\n");
                    } else {
                        String prof = leerTexto("Nombre del profesor: ");
                        String grupo = leerTexto("Grupo o motivo: ");
                        reservaciones[d][b] = prof + " (" + grupo + ")";
                        totalReservaciones++;
                        System.out.println("Reservacion guardada para " + diasSemana[d] + " a las " + bloquesHora[b] + ".\n");
                    }
                    break;
                }
                case 6:
                    System.out.println("\n--- VISTA SEMANAL DE RESERVACIONES ---");
                    for (int i = 0; i < diasSemana.length; i++) {
                        System.out.println(diasSemana[i] + ":");
                        for (int j = 0; j < bloquesHora.length; j++) {
                            String estado = reservaciones[i][j] == null ? "Disponible" : reservaciones[i][j];
                            System.out.println("  " + bloquesHora[j] + " -> " + estado);
                        }
                    }
                    System.out.println();
                    break;
                case 7: {
                    double valorTotalInv = 0;
                    for (int i = 0; i < totalInv; i++) valorTotalInv += cantidadesInv[i] * costosInv[i];
                    System.out.println("\n--- ESTADISTICAS Y COSTOS ---");
                    System.out.println("Total de prestamos: " + totalPrestamos);
                    System.out.println("Total de devoluciones: " + totalDevoluciones);
                    System.out.println("Total de reservaciones: " + totalReservaciones);
                    System.out.printf("Valor total del inventario: $%.2f%n%n", valorTotalInv);
                    break;
                }
                case 9: {
                    System.out.print("¿Seguro que deseas salir? (s/n): ");
                    String conf = sc.nextLine().trim().toLowerCase();
                    if (conf.equals("s")) {
                        System.out.println("\n--- RESUMEN FINAL ---");
                        System.out.println("Prestamos: " + totalPrestamos);
                        System.out.println("Devoluciones: " + totalDevoluciones);
                        System.out.println("Reservaciones: " + totalReservaciones);
                        System.out.println("¡Hasta luego!");
                    } else {
                        opcion = 0;
                        System.out.println("Salida cancelada.\n");
                    }
                    break;
                }
                default:
                    // INGRESE UN VALOR VALIDO
                    System.out.println("Opcion no valida.\n");
            }
        }
        sc.close();
    }
}
