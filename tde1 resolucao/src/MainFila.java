import java.util.Scanner;

public class MainFila {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fila fila = new Fila();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Inserir elemento");
            System.out.println("2 - Remover elemento");
            System.out.println("3 - Imprimir fila");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Digite um numero para inserir:");
                int valor = sc.nextInt();
                fila.insere(valor);
                System.out.println("Elemento inserido: " + valor);
                fila.imprime();
            }
            else if (opcao == 2) {
                if (!fila.estaVazia()) {
                    int removido = fila.remove();
                    System.out.println("Elemento removido: " + removido);
                } else {
                    System.out.println("Fila vazia! Não é possível remover.");
                }
                fila.imprime();
            }
            else if (opcao == 3) {
                fila.imprime();
            }
            else if (opcao == 0) {
                System.out.println("Saindo...");
            }
            else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
