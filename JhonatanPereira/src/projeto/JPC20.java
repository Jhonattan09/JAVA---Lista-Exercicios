package projeto;

import java.util.Scanner;

public class JPC20 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC20 - Sequência de Fibonacci (n termos)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos termos da sequência deseja ver? ");
        int n = sc.nextInt();

        int a = 0, b = 1; 
        System.out.println("Sequência de Fibonacci com " + n + " termos:");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int proximo = a + b;
            a = b;
            b = proximo;
        }

        sc.close();
    }
}
