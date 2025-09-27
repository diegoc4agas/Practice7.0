import java.util.Scanner;

public class InteiroN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;

        System.out.println("Informe um número inteiro: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            soma += i;
            System.out.print(i+" ");
        }
        System.out.println("\nSoma = "+soma);

        sc.close();
    }
}
