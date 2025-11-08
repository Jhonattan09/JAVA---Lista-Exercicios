package projeto;

import java.util.Scanner;

public class JPC32 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC32 - Tabuada de um número (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número para ver sua tabuada: ");
        int num = sc.nextInt();

        int i = 1;

        do {
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        } while (i <= 10);

        sc.close();
    }
}

