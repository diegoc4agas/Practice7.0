import java.util.Scanner;

public class ExtraN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contadorI = 0;
        int contadorP = 0;
        int somaI = 0;
        int somaP = 0;

        System.out.print("Informe um número inteiro positivo: ");
        int n = sc.nextInt();

        System.out.print("Números pares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                contadorP++;
                somaP += i;
                System.out.print("[" + i + "] ");
            }
        }
        System.out.println("\nQuantidade de números pares: "+contadorP+" \nTotal pares: "+somaP);
        System.out.println();

        System.out.print("Números ímpares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                contadorI++;
                somaI += i;
                System.out.print("[" + i + "] ");
            }
        }
        System.out.print("\nQuantidade de números ímpares: "+contadorI+" \nTotal ímpares: "+somaI);

        sc.close();
    }
}
