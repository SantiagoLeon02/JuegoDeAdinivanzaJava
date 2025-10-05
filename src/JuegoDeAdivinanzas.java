import java.util.Scanner;
import java.util.Random;
public class JuegoDeAdivinanzas {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Juego de adivinanzas");
        //Se genera un numero aleatorio del 1 al 50

        int numeroSecreto = random.nextInt(50)+1;
        int intentos = 0;
        int adivinanza = 0;
        final int INTENTOSMAXIMOS = 5;

        while (adivinanza != numeroSecreto && intentos < INTENTOSMAXIMOS){
            System.out.print("Adivnia el numeor 1 al 50: ");
            adivinanza = in.nextInt();

            //Agregar orientacion

            if(adivinanza < numeroSecreto){
                System.out.println("El numero secreto es mayor");
            } else if (adivinanza>numeroSecreto) {
                System.out.println("El numero secreto es menor");
            }

            //se incrementa la variable de intentos
            intentos++;
        }

        if (adivinanza == numeroSecreto){
            System.out.printf("Adivinastes el numero secreto en %d intentos%n ", intentos);
        }else {
            System.out.printf("Agostastes tus intentos: %d%n", INTENTOSMAXIMOS);
            System.out.printf("El número secreto era: %d%n", numeroSecreto);
        }

    }
}
