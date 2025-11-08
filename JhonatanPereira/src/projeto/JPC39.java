package projeto;

import java.util.Scanner;

public class JPC39 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC39 - Validar número entre 1 e 5 (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = sc.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println("Valor inválido! Tente novamente.\n");
            }

        } while (numero < 1 || numero > 5);

        System.out.println("Número válido digitado: " + numero);
        sc.close();
    }
}
