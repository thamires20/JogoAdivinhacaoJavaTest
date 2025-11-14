import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativa;
        int tentativas = 0;

        System.out.println("Bem vindo ao jogo de adivinhaçao!");
        System.out.println("Tente adivinhar o número entre 1 e 100. \n");

        do {
            System.out.print("Digite seu palpite: ");
            tentativa = entrada.nextInt();
            tentativas++;

            if (tentativa < numeroSecreto) {
                System.out.println("O número é MAIOR!");
            } else if (tentativa > numeroSecreto) {
                System.out.println("O número é MENOR!");
            } else {
                System.out.println("\n Parabéns! Você acertou!");
                System.out.println("Número de tentativas: " + tentativas);
            }
        } while (tentativa != numeroSecreto);

        entrada.close();
    }
}