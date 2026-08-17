import java.util.Scanner;

public class TarefaRepeticao {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        int n;
        do {
            System.out.print("Digite um número positivo: ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Número inválido. Tente de novo.");
            }
        } while (n <= 0);
        System.out.println("Crescente:");
        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }
        System.out.println("Decrescente:");
        for (int i = n; i >= 0; i--) {
            System.out.println(i);
        }

        int repeticoes;

        if (nome.length() > 6) {
            repeticoes = n;
        } else {
            repeticoes = 1;
        }

        int contador = 0;
        while (contador < repeticoes) {
            System.out.println(nome);
            contador++;
        }
        scanner.close();
    }
}