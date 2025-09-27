import java.util.Scanner;

public class ImparN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        int soma = 0;

        System.out.println("Informe um número inteiro: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
                contador++;
                soma += i;
            }

        }
        System.out.println("\nQuantidade de números ímpares: "+contador+"\nTotal: "+soma);

        sc.close();
    }
}
