import java.util.Scanner;

public class MainPilha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha pilha = new Pilha();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Inserir elemento");
            System.out.println("2 - Remover elemento");
            System.out.println("3 - Imprimir pilha");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Digite um numero para inserir:");
                int valor = sc.nextInt();
                pilha.insere(valor);
                System.out.println("Numero inserido: " + valor);
                pilha.imprime();
            }
            else if (opcao == 2) {
                if (!pilha.estaVazia()) {
                    int removido = pilha.remove();
                    System.out.println("Numero removido: " + removido);
                } else {
                    System.out.println("Pilha vazia! Não é possível remover.");
                }
                pilha.imprime();
            }
            else if (opcao == 3) {
                pilha.imprime();
            }
            else if (opcao == 0) {
                System.out.println("Saindo...");
            }
            else {
                System.out.println("Opção inválida!!");
            }
        }

        sc.close();
    }
}
