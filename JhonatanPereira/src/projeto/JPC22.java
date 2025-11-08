package projeto;

import java.util.Scanner;

public class JPC22 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC22 - Soma de números até digitar zero*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int num;
        int soma = 0;

        System.out.println("Digite números para somar (digite 0 para sair):");
        num = sc.nextInt();

        while (num != 0) {
            soma += num;
            num = sc.nextInt();
        }

        System.out.println("A soma dos números digitados é: " + soma);
        sc.close();
    }
}
