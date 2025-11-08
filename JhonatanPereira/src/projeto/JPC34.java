package projeto;

import java.util.Scanner;

public class JPC34 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC34 - Pedir senha até acertar (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();

            if (senha != 1111) {
                System.out.println("Senha incorreta! Tente novamente.");
            }

        } while (senha != 1111);

        System.out.println("Acesso liberado!");
        sc.close();
    }
}
