package projeto;

import java.util.Scanner;

public class JPC37 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC37 - Soma até número múltiplo de 10 (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);

        int numero;
        int soma = 0;

        do {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();
            soma += numero;
        } while (numero % 10 != 0);

        System.out.println("Soma total dos números digitados: " + soma);
        System.out.println("Programa encerrado.");

        sc.close();
    }
}
