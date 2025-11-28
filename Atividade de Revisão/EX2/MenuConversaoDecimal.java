import java.util.Scanner;

class Pilha {
    private int elementos[];
    private int topo;

    public Pilha(int tamanho) {
        elementos = new int[tamanho];
        topo = -1;
    }

    public void empilhar(int elemento) {
        elementos[++topo] = elemento;
    }

    public int desempilhar() {
        return elementos[topo--];
    }

    public int topo() {
        return elementos[topo];
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public int tamanho() {
        return topo + 1;
    }

    public void limpar() {
        topo = -1;
    }
}

public class MenuConversaoDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha pilha = new Pilha(32);

        int opcao;
        int numeroDecimal = -1;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Inserir número decimal");
            System.out.println("2 - Converter para binário");
            System.out.println("3 - Ver topo da pilha");
            System.out.println("4 - Ver tamanho da pilha");
            System.out.println("5 - Verificar se a pilha está vazia");
            System.out.println("6 - Limpar a pilha");
            System.out.println("7 - Encerrar");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite um número decimal positivo: ");
                    numeroDecimal = sc.nextInt();
                    if (numeroDecimal <= 0) {
                        System.out.println("O número deve ser maior que zero.");
                        numeroDecimal = -1;
                        break;
                    }
                    pilha.limpar();
                    int n = numeroDecimal;

                    while (n > 0) {
                        pilha.empilhar(n % 2);
                        n = n / 2;
                    }

                    System.out.println("Número inserido e restos empilhados com sucesso!");
                    break;

                case 2:
                    if (pilha.estaVazia()) {
                        System.out.println("A pilha está vazia! Insira um número primeiro.");
                        break;
                    }
                    System.out.print("Binário: ");
                    while (!pilha.estaVazia()) {
                        System.out.print(pilha.desempilhar());
                    }
                    System.out.println();
                    break;

                case 3:
                    if (pilha.estaVazia()) {
                        System.out.println("A pilha está vazia!");
                    } else {
                        System.out.println("Topo da pilha = " + pilha.topo());
                    }
                    break;

                case 4:
                    System.out.println("Tamanho da pilha = " + pilha.tamanho());
                    break;

                case 5:
                    if (pilha.estaVazia()) {
                        System.out.println("A pilha está vazia.");
                    } else {
                        System.out.println("A pilha NÃO está vazia.");
                    }
                    break;

                case 6:
                    pilha.limpar();
                    System.out.println("Pilha limpa!");
                    break;

                case 7:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 7);
    }
}
