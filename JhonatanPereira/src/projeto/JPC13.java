package projeto;

public class JPC13 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC13 - Soma dos 100 primeiros números naturais*");
        System.out.println("************************************");
        
        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i; // soma = soma + i
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);
    }
}
