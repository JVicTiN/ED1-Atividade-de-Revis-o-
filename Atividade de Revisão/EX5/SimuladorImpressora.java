import java.util.Scanner;

public class SimuladorImpressora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaDinamica fila = new FilaDinamica();

        int opcao;

        do {
            System.out.println("\n====== SIMULADOR DE IMPRESSORA ======");
            System.out.println("1 - Adicionar documento");
            System.out.println("2 - Processar documento");
            System.out.println("3 - Cancelar documento específico");
            System.out.println("4 - Mostrar fila de impressão");
            System.out.println("5 - Total de páginas na fila");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome do documento: ");
                    String nome = sc.nextLine();
                    System.out.print("Número de páginas: ");
                    int pag = sc.nextInt();
                    fila.enfileirar(nome, pag);
                    System.out.println("Documento adicionado!");
                    break;

                case 2:
                    No impresso = fila.desenfileirar();
                    if (impresso == null) {
                        System.out.println("Nenhum documento na fila!");
                    } else {
                        System.out.println("Imprimindo: " + impresso.nomeDoc +
                                           " (" + impresso.paginas + " páginas)");
                    }
                    break;

                case 3:
                    System.out.print("Nome do documento a cancelar: ");
                    String cancelarNome = sc.nextLine();

                    if (fila.cancelar(cancelarNome)) {
                        System.out.println("Documento cancelado!");
                    } else {
                        System.out.println("Documento não encontrado!");
                    }
                    break;

                case 4:
                    fila.mostrarFila();
                    break;

                case 5:
                    System.out.println("Total de páginas na fila: " + fila.totalPaginas());
                    break;

                case 6:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);
    }
}
