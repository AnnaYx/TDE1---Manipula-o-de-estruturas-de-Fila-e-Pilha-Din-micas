

public class Pilha {
    private No topo = null;

    public void insere(int x) {
        No novo = new No(x);
        novo.proximo = topo;
        topo = novo;

    }

    public int remove() {
        if (topo == null) {
            System.out.println("Pilha vazia!! Não da para remover");
            return -1;
        }
        int valor = topo.valor;
        topo = topo.proximo;
        return valor;

    }

    public void imprime() {
        if (topo == null) {
            System.out.println("Pilha vazia!!!");
            return;

        }
        No atual = topo;
        System.out.println("Elementos da pilha: ");
        while (atual != null) {
            System.out.println(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();

    }

    public boolean estaVazia() {
        return topo == null;
    }
}