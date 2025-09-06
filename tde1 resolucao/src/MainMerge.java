import java.util.Scanner;

public class MainMerge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fila filaA = new Fila();
        Fila filaB = new Fila();

        System.out.println("Quantos elementos na fila A?");
        int nA = sc.nextInt();
        for (int i = 0; i < nA; i++) {
            System.out.println("Digite elemento " + (i+1) + " da fila A (em ordem crescente):");
            filaA.insere(sc.nextInt());
        }

        System.out.println("Quantos elementos na fila B?");
        int nB = sc.nextInt();
        for (int i = 0; i < nB; i++) {
            System.out.println("Digite elemento " + (i+1) + " da fila B (em ordem crescente):");
            filaB.insere(sc.nextInt());
        }

        Fila filaC = Merge.mergeFilas(filaA, filaB);

        System.out.println("Fila C (merge):");
        filaC.imprime();

        sc.close();
    }
}
