package projeto;

import java.util.Scanner;

public class JPC10 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC10 - Ano bissexto*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um ano: ");
        int ano = sc.nextInt();
        
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
            System.out.println(ano + " é um ano BISSEXTO ✅");
        else
            System.out.println(ano + " NÃO é um ano bissexto ❌");
        
        sc.close();
    }
}
