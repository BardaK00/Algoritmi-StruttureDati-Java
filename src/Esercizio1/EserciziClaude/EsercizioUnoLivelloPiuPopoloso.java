package Esercizio1.EserciziClaude;
import AlberoBinario.*;
import java.util.*;
public class EsercizioUnoLivelloPiuPopoloso {
    public static int verificaLivelloPiuPopoloso(AlberoBinario a) {
        //if(a == null)throw new IllegalArgumentException("albero vuoto");
        //non necessario per assunzione
        int livelloControllato = 0;
        int livelloPopoloso = 0;
        int nodiLivelloPopoloso = 0;
        //verifica BFS
        Queue<AlberoBinario> coda = new LinkedList<>();
        coda.add(a);
        while(!coda.isEmpty()){
            int size = coda.size();
            for (int i = 0;i<size;i++){
                var nodo = coda.poll();
                if(nodo.sinistro() != null)coda.add(nodo.sinistro());
                if(nodo.destro() != null)coda.add(nodo.destro());
            }
            livelloControllato++;

            if(size < coda.size() && nodiLivelloPopoloso<coda.size()){
                livelloPopoloso = livelloControllato;
                nodiLivelloPopoloso = coda.size();
            }
        }
        return livelloPopoloso;
    }
}
