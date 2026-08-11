    import java.util.Scanner;
    import java.util.ArrayList; 
    

public class mandados {
        
         // 1. Crear un ArrayList de palabras
        ArrayList<String> listamandados = new ArrayList<>();

        // 2. Agregar palabras fijas
        listamandados.add("Hola");
        listamandados.add("Grupo");
        listamandados.add("de");
        listamandados.add("Programación");

        // 3. Mostrar todas las palabras (for-each)
        System.out.println("=== LISTA DE MANDADOS ===");
        for(String mandados : listamandados){
            System.out.println(mandados);
        }

        System.out.println("\n");

        // 4. Obtener la primera palabra (get)
        System.out.println("=== PRIMER MANDADO ===");
        System.out.println(listamandados.get(0));

        System.out.println("\n");

        // 5. Reemplazar la primera palabra (set)
        System.out.println("=== REEMPLAZAR PRIMERA PALABRA ===");
        listamandados.set(0, "Buenas tardes");
        System.out.println("✓ Cambiado: ahora la posición 0 es \"" + listamandados.get(0) + "\"");

        System.out.println("\n");

        // 6. Eliminar la primera palabra (remove)
        System.out.println("=== ELIMINAR PRIMERA PALABRA ===");
        String eliminada = listamandados.remove(0);
        System.out.println("✓ Eliminada: \"" + eliminada + "\"");

        System.out.println("\n");

        // 7. Cantidad de elementos (size)
        System.out.println("=== CANTIDAD DE ELEMENTOS ===");
        System.out.println("La lista tiene " + listamandados.size() + " palabra(s)");

        System.out.println("\n");

        // 8. Ingresar una palabra por teclado y agregarla
        System.out.println("=== AGREGAR DESDE TECLADO ===");
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingresa una palabra: ");
        String palabra = scan.nextLine();
        listamandados.add(palabra);

        // 9. Mostrar la lista final
        System.out.println("\n=== LISTA FINAL ===");
        for(String p : listamandados){
            System.out.println(p);
        }

        scan.close();
    }
