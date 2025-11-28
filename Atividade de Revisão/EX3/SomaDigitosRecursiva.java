import java.util.Scanner;

public class SomaDigitosRecursiva {

    public static int somaDigitos(int n) {
        if (n < 10) {
            return n;
        }

        return (n % 10) + somaDigitos(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int numero = sc.nextInt();

        int resultado = somaDigitos(numero);

        System.out.println("A soma dos dígitos é: " + resultado);
    }
}
