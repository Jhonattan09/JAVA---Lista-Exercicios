package projeto;

import java.util.Scanner;

public class JPC02 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC02 - Número par ou ímpar*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();

        if (num % 2 == 0)
            System.out.println("O número " + num + " é PAR.");
        else
            System.out.println("O número " + num + " é ÍMPAR.");
        
        sc.close();
    }
}
