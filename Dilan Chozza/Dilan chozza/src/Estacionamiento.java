import java.util.Scanner;
import com.fazecast.jSerialComm.SerialPort;

public class Estacionamiento {
    public static void main(String[] args) {

        // PASO 1: Ajustar el puerto COM según su computadora
        String puertoNombre = "COM3"; 
        SerialPort puerto = SerialPort.getCommPort(puertoNombre);
        puerto.setBaudRate(9600);

        // PASO 2: Declarar la variable acumuladora (empieza en 0)
        int ingresos =  0;

        if (puerto.openPort()) {
            System.out.println("CONECTADO CON ÉXITO A ARDUINO EN " + puertoNombre);
            System.out.println("=== SISTEMA DE ESTACIONAMIENTO INICIADO ===");

            Scanner lectorArduino = new Scanner(puerto.getInputStream());

            // Escuchamos el puerto serie continuamente:
            while (lectorArduino.hasNextLine()) {
                
                String mensaje = lectorArduino.nextLine().trim();

                // PASO 3: Comprobar si el mensaje enviado por Arduino es "INGRESO"
                if (mensaje.equals("INGRESO")) {

                    // PASO 4: Sumar 1 a la variable ingresos
                    ingresos =  ingresos + 1;

                    System.out.println("¡NUEVO VEHÍCULO DETECTADO EN LA BARRERA!");
                    System.out.println("Total de vehículos ingresados hoy: " + ingresos);
                    System.out.println("--------------------------------------------------");
                }
            }
            
            puerto.closePort();
        } else {
            System.out.println("ERROR: No se pudo abrir el puerto " + puertoNombre);
        }
    }
}

