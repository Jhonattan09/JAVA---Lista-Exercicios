package projeto;

import java.util.Scanner;

public class JPC27 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC27 - Quantidade de números ímpares digitados*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int contador = 1;
        int impares = 0;

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º número: ");
            int num = sc.nextInt();

            if (num % 2 != 0) {
                impares++;
            }

            contador++;
        }

        System.out.println("Quantidade de números ímpares digitados: " + impares);
        sc.close();
    }
}
