package projeto;

import java.util.Scanner;

public class JPC26 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC26 - Verificar se um número é primo (while)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        int i = 1, divisores = 0;

        while (i <= num) {
            if (num % i == 0) {
                divisores++;
            }
            i++;
        }

        if (divisores == 2)
            System.out.println(num + " é primo.");
        else
            System.out.println(num + " não é primo.");

        sc.close();
    }
}
