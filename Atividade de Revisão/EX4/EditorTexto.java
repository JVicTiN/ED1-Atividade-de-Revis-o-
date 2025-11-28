import java.util.Scanner;

public class EditorTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDupla documento = new ListaDupla();

        int opcao;

        do {
            System.out.println("\n========== EDITOR DE TEXTO ==========");
            System.out.println("1 - Inserir linha no início");
            System.out.println("2 - Inserir linha no final");
            System.out.println("3 - Inserir linha em posição específica");
            System.out.println("4 - Remover linha");
            System.out.println("5 - Exibir documento (normal)");
            System.out.println("6 - Exibir documento (reverso)");
            System.out.println("7 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o texto da linha: ");
                    documento.inserirInicio(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Digite o texto da linha: ");
                    documento.inserirFim(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Digite o texto da linha: ");
                    String texto = sc.nextLine();
                    System.out.print("Digite a posição: ");
                    int pos = sc.nextInt();
                    documento.inserirPosicao(texto, pos);
                    break;

                case 4:
                    System.out.print("Digite a posição da linha que deseja remover: ");
                    int p = sc.nextInt();
                    documento.remover(p);
                    break;

                case 5:
                    documento.exibirFrente();
                    break;

                case 6:
                    documento.exibirTras();
                    break;

                case 7:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 7);
    }
}
