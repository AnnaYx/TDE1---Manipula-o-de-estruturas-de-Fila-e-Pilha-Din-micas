public class Fila {
    No inicio;
    private No fim;

    public void insere (int x){
        No novo = new No(x);
        if(fim == null) {
            inicio = fim = novo;
        }
        else{
            fim.proximo = novo;
            fim = novo;
        }
    }
    public int remove (){
        if(fim == null){
            System.out.println("Fila vazia!!");
            return -1;
        }
        int valor = inicio.valor;
        inicio = inicio.proximo;
        if ( inicio == null){
            fim = null;
        }
        return valor;
    }
    public void imprime (){
        if(inicio == null){
            System.out.println("Fila vazia!!!");
        }
        No atual = inicio;
        System.out.println("Elementos da fila: ");
        while(atual != null){
            System.out.println(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
    public boolean estaVazia() {
        return inicio == null;
    }

}
