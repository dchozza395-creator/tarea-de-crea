import java.util.ArrayList;
import java.util.Scanner;


public class App{
    public static void main(String[] args) throws Exception {
        
    // ArrayList<String> mandados = new ArrayList<>();


    Scanner scan = new Scanner(System.in);


// Crear el ArrayList 
ArrayList<alumno> lista = new ArrayList<>();

// Crear objetos Producto y agregarlos a la lista
alumno p1 = new alumno("Ezequiel", 16);
lista.add(p1);
alumno p2 = new alumno("Luciano", 15);
lista.add(p2);

int i = 0;
int num =0;


int opcion = -1;

while (opcion != 0) {
    System.out.println("1. Agregar");
    System.out.println("2. Listar");
    System.out.println("3. Mostrar aprobados");
    System.out.println("4. Mostrar  no aprobados");
    System.out.println("5. eliminar un alumno");
    System.out.println("6. modificar un alumno");
    System.out.println("0. Salir");
    opcion = scan.nextInt();
    scan.nextLine();

    switch (opcion) {
        case 1:
            // Completar: pedir datos, crear el Objeto y agregarlo a la lista
            
      // Pedir nombre
        System.out.println("Ingresa el nombre:");
        String nombre = scan.nextLine();

        // Pedir nota
        System.out.println("Ingresa la nota:");
        int edad = scan.nextInt();

        scan.nextLine();  // consumir el salto de línea
alumno p3 = new alumno(nombre, edad);
lista.add(p3);

            break;
        case 2:
            // Completar: recorrer la lista y mostrar todos los elementos
            // Recorrer y mostrar
for (alumno p : lista) {
    System.out.println(p.mostrar());
}
            break;

// Mostrar solo productos caros
case 3:
    System.out.println("=== PRODUCTOS CAROS ===");
    for (alumno p : lista) {
        if (p.aprobado()) {
            System.out.println(p.mostrar());
        }
    }
    break;

    // Mostrar solo productos NO caros
case 4:
    System.out.println("=== PRODUCTOS NO CAROS ===");
    for (alumno p : lista) {
        if (!p.aprobado()) {
            System.out.println(p.mostrar());
        }
    }
    break;

    case 5:
        // Mostrar lista numerada
        i = 0;
        for (alumno p : lista) {
            System.out.println(i + ". " + p.mostrar());
            i++;
        }
        System.out.print("Número a eliminar: ");
        num = scan.nextInt();
        scan.nextLine();
        lista.remove(num);
        System.out.println("✓ Eliminado" );
    break;

case 6:
        // Mostrar lista numerada
        i = 0;
        for (alumno p : lista) {
            System.out.println(i + ". " + p.mostrar());
            i++;
        }
        System.out.print("Número a modificar: ");
        num = scan.nextInt();
        scan.nextLine();
        System.out.print("Nuevo nombre: ");
        String nuevoNombre = scan.nextLine();
        System.out.print("Nuevo edad: ");
        int nuevoEdad = scan.nextInt();
        scan.nextLine();
        alumno modificado = new alumno(nuevoNombre, nuevoEdad);
        lista.set(num, modificado);
        System.out.println("✓ Modificado");
    break;

        case 0:
            System.out.println("Saliendo...");
            break;
        default:
            System.out.println("Opción inválida");

    scan.close();
    }
}

        // System.out.println("=== MENÚ DE OPCIONES ===");

        // // Variable para guardar la opción seleccionada por el usuario
        // int opcion = -1;

        // // El programa se ejecutará mientras el usuario no seleccione salir (0)
        // while(opcion != 0) {
        //     System.out.println("1. agregar un mandado nuevo");
        //     System.out.println("2. ver mandados");
        //     System.out.println("0. Salir");

        //     // Leer la opción ingresada por el usuario
        //     System.out.print("Ingresa una opción: ");
        //     opcion = scan.nextInt();
        //     scan.nextLine();

        //     // Según la opción, ejecutar un bloque diferente
        //     switch(opcion) {
        //         case 1:
        //             System.out.print("comprar pan: ");
        // String mandado = scan.nextLine();
        // mandados.add(mandado);
        //             break;
        //         case 2:
        //             System.out.println("Has seleccionado la opción 2");
        //             break;
        //         case 0:
        //             System.out.println("Saliendo del programa...");
        //             break;
        //         default:
        //             System.out.println("La opción no es válida, intenta de nuevo.");
        //     }
        // }
    //     // // Crea un objeto de la clase perro:
    //    // perro unPerro = new perro();

    //     // En el archivo App.java:
    // // En el main - TODO EN UNA LÍNEA:
    // perro p1 = new perro ("Firulais", 3 , "Labrador");

    // empleado p1 = new empleado ("marcelo",)
    

    // Scanner scan = new Scanner(System.in);

    //  // Se crea un ArrayList para guardar mascotas:
    //     ArrayList<mascota> listamascota = new ArrayList<>();

    //   // Pedir nombre
    //     System.out.println("Ingresa el nombre:");
    //     String nombre = scan.nextLine();

    //     // Pedir edad
    //     System.out.println("Ingresa la edad:");
    //     int edad = scan.nextInt();
    //     scan.nextLine();  // consumir el salto de línea

    //     // Pedir respecie
    //     System.out.println("Ingresa la especie:");
    //     String especie = scan.nextLine();

    //      // Crear un objeto mascota con los datos ingresados
    //     mascota unamascota = new mascota(nombre, edad, especie);

    //      //Se agrega a la lista:
    //     listamascota.add(unamascota);

    //      // Acá se agregan un par mas sólo para probar:
    //     unamascota = new mascota("Marcelo", 93, "Chancho");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Maria", 19, "Culebra");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Raul", 20, "Gallina");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Carlitos", 25, "Avestruz Verde");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Elias", 36, "Loro");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Dylan", 99, "Nutria");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Eloy", 53, "Angus");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Luciano", 70, "Morrocoy");
    //     listamascota.add(unamascota);
    //     unamascota = new mascota("Mariano", 17, "Obeja");
    //     listamascota.add(unamascota);



    //     // Se recorre la lista para mostrar los datos de cada elemento:
    //     System.out.println("=== LISTA DE MASCOTA ===");
    //     for(mascota p : listamascota){
    //         System.out.println(p.datos());
    //     }



        // //Asignarle valores a sus atributos:
        // unPerro.nombre = "Cheems";
        // unPerro.edad = 12;
        // unPerro.peso = 15.6;
        // unPerro.raza = "mestizo";

        
        // //Mostrar el nomre:
        // System.out.println("Nombre: " + unPerro.nombre);

        // // Llamar al mètodo "ladrar":
        // unPerro.ladrar();

//         // Crea un objeto de la clase estudiante:
//         estudiante uneEstudiante = new estudiante();


//         //Asignarle valores a sus atributos:
//         uneEstudiante.nombre = "Juan" ;
//         uneEstudiante.edad = 41 ;
//         uneEstudiante.curso = "Primero de Programacion" ;
//         uneEstudiante.promedio = 2.0 ;

        
//         //Mostrar el nomre:
//         System.out.println("Nombre: " + uneEstudiante.nombre);


// uneEstudiante.nombre = "ezequiel";
//         uneEstudiante.edad = 15;
//         uneEstudiante.curso = "Primero de programacion";
//         uneEstudiante.promedio =2.0;


        



    // int i 

    //     // Mientras i sea menor o igual a 10
    //     // Se repite la secuencio:
    // while (i<=15) {
    //     // Muestra el valor de i:

    //     System.out.println("El numero es: " +i);
    //     // Aumeta el valor de i en 1
    //     i++; // esto es lo mismo que hacer i = i+1;
    // }


    
    }
}
