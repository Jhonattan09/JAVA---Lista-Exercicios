package projeto;

import java.util.Scanner;

public class JPC35 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC35 - Número positivo obrigatório (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = sc.nextInt();

            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente.");
            }

        } while (numero <= 0);

        System.out.println("Número aceito: " + numero);
        sc.close();
    }
}
