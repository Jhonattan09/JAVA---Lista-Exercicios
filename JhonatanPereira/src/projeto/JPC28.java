package projeto;

public class JPC28 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC28 - Soma dos pares entre 1 e 100*");
        System.out.println("************************************");

        int i = 1;
        int soma = 0;

        while (i <= 100) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
    }
}
