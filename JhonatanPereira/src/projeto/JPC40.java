package projeto;

import java.util.Scanner;

public class JPC40 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC40 - Maior número até digitar negativo (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int numero;
        int maior = Integer.MIN_VALUE; 

        do {
            System.out.print("Digite um número (negativo para encerrar): ");
            numero = sc.nextInt();

            if (numero >= 0 && numero > maior) {
                maior = numero;
            }

        } while (numero >= 0);

        if (maior == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número digitado foi: " + maior);
        }

        sc.close();
    }
}
