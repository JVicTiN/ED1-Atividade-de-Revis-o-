import java.util.Scanner;

class Nodo {
    String carta;
    Nodo prox;
    Nodo ant;

    public Nodo(String carta) {
        this.carta = carta;
        this.prox = null;
        this.ant = null;
    }
}

class Deque {
    private Nodo inicio;
    private Nodo fim;

    public Deque() {
        this.inicio = null;
        this.fim = null;
    }

    public boolean estaVazio() {
        return inicio == null;
    }

    public void inserirInicio(String carta) {
        Nodo novo = new Nodo(carta);

        if (estaVazio()) {
            inicio = fim = novo;
        } else {
            novo.prox = inicio;
            inicio.ant = novo;
            inicio = novo;
        }
        System.out.println("Inserido no início: " + carta);
    }

    public void inserirFim(String carta) {
        Nodo novo = new Nodo(carta);

        if (estaVazio()) {
            inicio = fim = novo;
        } else {
            novo.ant = fim;
            fim.prox = novo;
            fim = novo;
        }
        System.out.println("Inserido no fim: " + carta);
    }

    public void removerInicio() {
        if (estaVazio()) {
            System.out.println("Deque vazio!");
            return;
        }

        System.out.println("Removendo: " + inicio.carta);

        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.prox;
            inicio.ant = null;
        }
    }

    public void removerFim() {
        if (estaVazio()) {
            System.out.println("Deque vazio!");
            return;
        }

        System.out.println("Removendo: " + fim.carta);

        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.ant;
            fim.prox = null;
        }
    }

    public void frente() {
        if (estaVazio()) {
            System.out.println("Deque vazio!");
        } else {
            System.out.println("Primeira carta: " + inicio.carta);
        }
    }

    public void tras() {
        if (estaVazio()) {
            System.out.println("Deque vazio!");
        } else {
            System.out.println("Última carta: " + fim.carta);
        }
    }

    public void exibir() {
        if (estaVazio()) {
            System.out.println("Deque vazio!");
            return;
        }

        System.out.print("Cartas no deque: ");
        Nodo aux = inicio;
        while (aux != null) {
            System.out.print("[" + aux.carta + "] ");
            aux = aux.prox;
        }
        System.out.println();
    }

    // inverter ordem das cartas
    public void embaralhar() {
        if (estaVazio()) return;

        Nodo i = inicio;
        Nodo j = fim;

        while (i != j && i.ant != j) {
            String temp = i.carta;
            i.carta = j.carta;
            j.carta = temp;

            i = i.prox;
            j = j.ant;
        }

        System.out.println("Baralho invertido!");
    }

    public void limpar() {
        while (!estaVazio()) {
            removerInicio();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Deque d = new Deque();
        int opc;
        String carta;

        do {
            System.out.println("\n=== JOGO DE CARTAS (DEQUE) ===");
            System.out.println("1 - Inserir no início");
            System.out.println("2 - Inserir no fim");
            System.out.println("3 - Remover do início");
            System.out.println("4 - Remover do fim");
            System.out.println("5 - Mostrar primeira carta");
            System.out.println("6 - Mostrar última carta");
            System.out.println("7 - Exibir todas as cartas");
            System.out.println("8 - Embaralhar (inverter)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    System.out.print("Carta: ");
                    carta = sc.nextLine();
                    d.inserirInicio(carta);
                    break;

                case 2:
                    System.out.print("Carta: ");
                    carta = sc.nextLine();
                    d.inserirFim(carta);
                    break;

                case 3:
                    d.removerInicio();
                    break;

                case 4:
                    d.removerFim();
                    break;

                case 5:
                    d.frente();
                    break;

                case 6:
                    d.tras();
                    break;

                case 7:
                    d.exibir();
                    break;

                case 8:
                    d.embaralhar();
                    break;
            }

        } while (opc != 0);

        d.limpar();
        sc.close();
    }
}
