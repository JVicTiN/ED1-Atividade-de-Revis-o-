import java.util.Scanner;

public class HistoricoNavegacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilhaDinamica historico = new PilhaDinamica();

        int opcao;

        do {
            System.out.println("\n====== HISTÓRICO DE NAVEGAÇÃO ======");
            System.out.println("1 - Visitar nova página");
            System.out.println("2 - Voltar página");
            System.out.println("3 - Página atual");
            System.out.println("4 - Exibir histórico completo");
            System.out.println("5 - Limpar histórico");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite a URL: ");
                    String url = sc.nextLine();
                    historico.empilhar(url);
                    System.out.println("Página visitada!");
                    break;

                case 2:
                    String removida = historico.desempilhar();
                    if (removida == null) {
                        System.out.println("Não há páginas anteriores!");
                    } else {
                        System.out.println("Voltando da página: " + removida);
                    }
                    break;

                case 3:
                    String atual = historico.topo();
                    if (atual == null) {
                        System.out.println("Nenhuma página aberta!");
                    } else {
                        System.out.println("Página atual: " + atual);
                    }
                    break;

                case 4:
                    historico.exibirHistorico();
                    break;

                case 5:
                    historico.limpar();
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
