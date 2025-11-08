package projeto;

import java.util.Scanner;

public class JPC23 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC23 - Senha correta*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        final String SENHA_CORRETA = "1234"; // senha definida
        String senha;

        System.out.print("Digite a senha: ");
        senha = sc.nextLine();

        while (!senha.equals(SENHA_CORRETA)) {
            System.out.println("Senha incorreta! Tente novamente:");
            senha = sc.nextLine();
        }

        System.out.println("Acesso permitido!");
        sc.close();
    }
}
