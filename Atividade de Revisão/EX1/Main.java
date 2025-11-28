import java.util.Scanner;

class Fila {
    private int[] dados;
    private int inicio;
    private int fim;
    private int tamanho;
    private int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        dados = new int[capacidade];
        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public void enfileirar(int valor) {
        if (tamanho == capacidade) {
            System.out.println("Fila cheia!");
            return;
        }
        dados[fim] = valor;
        fim++;
        tamanho++;
        System.out.println("Enfileirado: " + valor);
    }

    public int desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return -1;
        }
        int valor = dados[inicio];
        inicio++;
        tamanho--;
        return valor;
    }

    public int frente() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return -1;
        }
        return dados[inicio];
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void mostrar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.print("Fila: ");
        for (int i = inicio; i < fim; i++) {
            System.out.print(dados[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Escolher capacidade da fila
        System.out.print("Digite a capacidade da fila: ");
        int capacidade = sc.nextInt();

        Fila fila = new Fila(capacidade);

        // Inserção inicial
        System.out.print("Quantos itens deseja inserir inicialmente? ");
        int qtdInicial = sc.nextInt();

        for (int i = 0; i < qtdInicial; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            int valor = sc.nextInt();
            fila.enfileirar(valor);
        }

        int opcao;

        do {
            System.out.println("\n===== MENU FILA =====");
            System.out.println("1 - Enfileirar");
            System.out.println("2 - Desenfileirar");
            System.out.println("3 - Frente");
            System.out.println("4 - Tamanho");
            System.out.println("5 - Esta vazia?");
            System.out.println("6 - Mostrar fila");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para enfileirar: ");
                    int v = sc.nextInt();
                    fila.enfileirar(v);
                    break;

                case 2:
                    int removido = fila.desenfileirar();
                    if (removido != -1)
                        System.out.println("Desenfileirado: " + removido);
                    break;

                case 3:
                    int frente = fila.frente();
                    if (frente != -1)
                        System.out.println("Frente da fila: " + frente);
                    break;

                case 4:
                    System.out.println("Tamanho da fila: " + fila.tamanho());
                    break;

                case 5:
                    System.out.println(fila.estaVazia() ? "Fila vazia" : "Fila NÃO está vazia");
                    break;

                case 6:
                    fila.mostrar();
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}

