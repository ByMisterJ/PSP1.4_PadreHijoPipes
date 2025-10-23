import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HijoPipe {
    public static void main(String[] args) {
        try {
            // Leer lo que el padre envía
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String mensaje = br.readLine();

            // Responder al padre
            System.out.println("Hijo recibe: " + mensaje);
            System.out.println("Hola padre, soy el hijo y recibí tu mensaje.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
