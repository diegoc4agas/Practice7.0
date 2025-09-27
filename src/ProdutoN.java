import java.util.Scanner;

public class ProdutoN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        int produto = 1;
        int contador = 0;

        System.out.println("Informe um número inteiro: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Digite um número maior que zero!");
        } else {
            for (int i = 1; i <= n; i++) {
                soma += i;
                produto *= i;
                contador++;

                System.out.print(i+" ");
            }
            double media = (double) soma / contador;

            System.out.println("\nSoma = "+soma);
            System.out.println("Média = "+media);
            System.out.println("Produto = "+produto);
        }
        sc.close();
    }
}
