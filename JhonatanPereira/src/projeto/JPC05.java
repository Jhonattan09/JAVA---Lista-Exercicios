package projeto;

import java.util.Scanner;

public class JPC05 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC05 - Notas e aprovação*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        double n1 = sc.nextDouble();
        
        System.out.print("Digite a segunda nota: ");
        double n2 = sc.nextDouble();
        
        double media = (n1 + n2) / 2;
        
        System.out.println("------------------------------------");
        System.out.println("Média final: " + media);
        
        if (media >= 7)
            System.out.println("Situação: APROVADO ✅");
        else if (media >= 4 && media < 7)
            System.out.println("Situação: RECUPERAÇÃO ⚠️");
        else
            System.out.println("Situação: REPROVADO ❌");
        
        sc.close();
    }
}

