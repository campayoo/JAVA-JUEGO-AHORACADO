import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String palabraSecreta = getString();

        int intentosMaximos = 10;
        int intento = 0;
        boolean estaAdivinada = false;

        char[] letrasAdivinadas = new char[palabraSecreta.length()];

        // Inicializamos el array con '_'
        Arrays.fill(letrasAdivinadas, '_');

        while (!estaAdivinada && intento < intentosMaximos) {

            System.out.println("Palabra a adivinar: " + String.valueOf(letrasAdivinadas));
            System.out.println("Introduce una letra: ");

            char letra = Character.toLowerCase(scanner.next().charAt(0));

            boolean letraCorrecta = false;
            boolean letraRepetida = false;

            // Comprobar si la letra ya fue usada
            for (char letrasAdivinada : letrasAdivinadas) {
                if (letrasAdivinada == letra) {
                    letraRepetida = true;
                    break;
                }
            }

            if (!letraRepetida) {
                // Revisar si la letra está en la palabra secreta
                for (int i = 0; i < palabraSecreta.length(); i++) {
                    if (palabraSecreta.charAt(i) == letra) {
                        letrasAdivinadas[i] = letra;
                        letraCorrecta = true;
                    }
                }

                if (!letraCorrecta) {
                    intento++;
                    System.out.println("Incorrecto! Te quedan " + (intentosMaximos - intento) + " intentos");
                }
            } else {
                System.out.println("¡Ya has ingresado esa letra! Intenta con otra.");
            }

            // Verificar si se completó la palabra
            if (String.valueOf(letrasAdivinadas).equals(palabraSecreta)) {
                estaAdivinada = true;
                System.out.println("¡Felicidades, has adivinado la palabra secreta! " + palabraSecreta);
            }
        }

        if (!estaAdivinada) {
            System.out.println("Qué pena, te has quedado sin intentos. La palabra era: " + palabraSecreta);
        }

        scanner.close();
    }

    private static String getString() {
        Random random = new Random();

        // ----------- LISTA DE PALABRAS --------------
        String[] palabras = {
                "clorofila", "computadora", "programacion", "elefante", "mariposa",
                "hipopotamo", "paralelepipedo", "astronomia", "ventilador",
                "albahaca", "telefono", "sandwich", "galaxia", "armonica",
                "historia", "zapatero", "teclado", "pantalla", "universo"
        };
        // ----------------------------------------------

        // Elegimos una palabra aleatoria
        return palabras[random.nextInt(palabras.length)];
    }
}
