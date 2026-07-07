package Esercizio1.EserciziClaude;
import java.util.*;
import AlberoBinario.*;
public class EsercizioUnoNodiFogliaNegativi {
    public static int contaNodiFogliaNegativiVisitivaAmpiezza(AlberoBinario a){
        int nodiFoglia = 0;
        if (a == null)throw new IllegalArgumentException("albero vuoto");
        Queue<AlberoBinario> coda = new LinkedList<>();
        coda.add(a);
        while(!coda.isEmpty()){
            int size = coda.size();
            for(int i = 0;i<size;i++){
                var nodo = coda.poll();
                if (nodo.sinistro() == null && nodo.destro() == null && nodo.val() < 0 ){
                    //nodo foglia
                    nodiFoglia++;
                }
                if(nodo.sinistro() != null)coda.add(nodo.sinistro());
                if(nodo.destro() != null)coda.add(nodo.destro());
            }
        }
        return nodiFoglia;
    }

    public static int contaNodiFogliaNegativiVisitivaProfondita(AlberoBinario a){
        if (a == null)return 0;
        int cont = 0;
        if(a.sinistro() == null && a.destro() == null && a.val()<0)cont = 1;

        return cont+contaNodiFogliaNegativiVisitivaProfondita(a.sinistro())+contaNodiFogliaNegativiVisitivaProfondita(a.destro());

    }


}
