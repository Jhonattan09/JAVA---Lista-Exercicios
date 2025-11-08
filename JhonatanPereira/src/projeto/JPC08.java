package projeto;

import java.util.Scanner;

public class JPC08 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC08 - Login simples*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        
        // Login e senha pré-definidos
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";
        
        System.out.print("Digite o usuário: ");
        String usuario = sc.nextLine();
        
        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();
        
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
            System.out.println("Login realizado com sucesso! ✅");
        else
            System.out.println("Usuário ou senha incorretos. ❌");
        
        sc.close();
    }
}
