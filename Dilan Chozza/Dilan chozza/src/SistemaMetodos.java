import java.util.Scanner;

public class SistemaMetodos {
    // 1. Declará el método mostrarBanner() aquí
    static void mostrarBanner() {
        System.out.println("=================================");
        System.out.println("=== SISTEMA DE MÉTODOS EN JAVA ===");
        System.out.println("=================================");
    }

     // 2. Declará el método mostrarInfoCurso() aquí
    static void mostrarInfoCurso() {
        System.out.println("=================================");
        System.out.println("=== CURSO: PROGRAMACIÓN EN JAVA ===");
        System.out.println("=== PROFESOR: LUCIANO PARENTELI ===");
        System.out.println("=================================");
    }

     // 3. Declará el método mostrarDespedida() aquí
    static void mostrarDespedida() {
        System.out.println("=================================");
        System.out.println("=== GRACIAS POR UTILIZAR EL SISTEMA ===");
        System.out.println("=================================");
    }

    // Método que RECIBE un nombre y un curso por parámetros
    static void saludarAlumno(String nombre, String grupo) {
        System.out.println("¡Hola " + nombre + ", bienvenido/a al grupo " + grupo + "!");
    }
    // Método que RECIBE un nombre y un curso por parámetros
    static void mostrarInfoAlumno(String nombre, String grupo) {
        System.out.println("¡Hola " + nombre + ", bienvenido/a al grupo " + grupo + "!");
    }

    static void mostrarFichaResumida(String nombre, int edad) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
    }

// Ejemplo de método con un for para imprimir 'cantidad' de asteriscos
static void imprimirLineaDeAsteriscos(int cantidad) {
    for (int i = 0; i < cantidad; i++) {
        System.out.print("*");
    }
    System.out.println(); // Salto de línea al final
}

static void mostrarTablaMultiplicar(int numero) {
    for (int i = 1; i <= 10; i++) {
        System.out.println(numero + " x " + i + " = " + (numero * i));
    }
}

    static void registrarAlumno() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el nombre del alumno: ");
        String nombre = scan.nextLine();

        System.out.print("Ingrese la edad del alumno: ");
        int edad = scan.nextInt();

        // Crear un objeto de la clase alumno
        alumno nuevoAlumno = new alumno(nombre, edad);

        // Mostrar los datos del alumno registrado
        System.out.println("Alumno registrado: " + nuevoAlumno.mostrar());
        System.out.println("¿Aprobado? " + (nuevoAlumno.aprobado() ? "Sí" : "No"));

        mostrarFichaResumida(nuevoAlumno.getNombre(), nuevoAlumno.getEdad());
        scan.close();
    }

    static int calcularAñoNacimiento(int edad) {
    int anioActual = 2026;
    int anioNacimiento = anioActual - edad;
    
    // Devolvemos el dato procesado al programa
    return anioNacimiento;
}

static boolean esMayorDeEdad(int edad) {
    // evaluamos la condición (devuelve true si la cumple, false si no)
    if (edad >= 18) {
        return true;
    } else {
        return false;
    }
}



    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    int opcion = -1;

    // 2. Bucle while mientras la opción sea diferente de 0
    while (opcion != 0) {
    
    System.out.println("=== OPCIONES ===");
    // Escribe aquí los println para mostrar las opciones: 
    // 1) Ver Info del Curso. 2) Ver Banner de Inicio. 0) Salir del programa. 
    System.out.println("1. Mostrar Banner");
    System.out.println("2. Mostrar Info del Curso");
    System.out.println("3. Mostrar Despedida");
    System.out.println("4. Registrar Alumno");
    System.out.println("0. Salir del programa");

    System.out.print("Elija una opción: ");
    opcion = scan.nextInt();

    switch (opcion) {
        case 1:
            /* Invocá aquí a mostrarBanner() */;
            mostrarBanner();
            break;

        case 2:
            /* Invocá aquí a mostrarInfoCurso() */;
            mostrarInfoCurso();
            break;

        case 3:
            /* Invocá aquí a mostrarDespedida() */;
            mostrarDespedida();
            break;

        case 4: 
            /* Invocá aquí a registrarAlumno() */;
            registrarAlumno();
            break;

        case 0:
            /* Invocá aquí a Salir del programa() */;
            System.out.println("Saliendo del programa...");
            break;

        default:
            System.out.println("Opción no válida");

    }

    int edadProbada = 16;

    // Invocamos al método directamente dentro de la condición del if
    if (esMayorDeEdad(edadProbada)) {
        System.out.println("El alumno es Mayor de Edad.");
    } else {
        System.out.println("El alumno es Menor de Edad.");
    }

    

}

        // En el main, probá llamar a tus 3 métodos para ver el resultado
        // saludarAlumno("María", "3A");
        // mostrarInfoAlumno("María", "3A");
        // saludarAlumno("Carlos", "3B");
        // mostrarInfoAlumno("Carlos", "3B");
        // mostrarFichaResumida("María", 16);
        // mostrarFichaResumida("Carlos", 17);
        // imprimirLineaDeAsteriscos(20);
        // mostrarTablaMultiplicar(5);
        scan.close();
    }
}
