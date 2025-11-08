package projeto;

import java.util.Scanner;

public class JPC04 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC04 - Pode votar?*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        
        if (idade < 16)
            System.out.println("Você NÃO pode votar.");
        else if ((idade >= 16 && idade < 18) || idade > 70)
            System.out.println("O voto é OPCIONAL.");
        else
            System.out.println("O voto é OBRIGATÓRIO.");
        
        sc.close();
    }
}
