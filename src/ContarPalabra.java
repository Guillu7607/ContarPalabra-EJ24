import java.io.*;

public class ContarPalabra {
    public static void main(String[] args) {
        String palabra = "hola"; // palabra a buscar

        try (BufferedReader reader = new BufferedReader(new FileReader("archivo.txt"))) {
            String linea;
            int contador = 0;

            while ((linea = reader.readLine()) != null) {
                if (linea.contains(palabra)) {
                    contador++;
                }
            }

            System.out.println("Número de líneas que contienen '" + palabra + "': " + contador);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
