public class Merge {
    public static Fila mergeFilas(Fila A, Fila B){
        Fila C = new Fila();

        while(!A.estaVazia() && !B.estaVazia()){
            if (A.inicio.valor <= B.inicio.valor){
                C.insere(A.remove());
            }
            else {
                C.insere(B.remove());
            }

        }

        while (!A.estaVazia()){
            C.insere(A.remove());
        }
        while (!B.estaVazia()){
            C.insere(B.remove());
        }
        return C;
    }


}
