package projeto;

import java.util.Scanner;

public class JPC24 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC24 - Verificar se um número é positivo*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Digite um número: ");
            num = sc.nextInt();

            if (num <= 0)
                System.out.println("Número não é positivo, tente novamente.");

        } while (num <= 0);

        System.out.println("Número positivo digitado: " + num);
        sc.close();
    }
}
