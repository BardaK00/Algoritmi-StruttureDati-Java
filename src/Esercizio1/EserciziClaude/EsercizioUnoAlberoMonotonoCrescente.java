package Esercizio1.EserciziClaude;
import java.util.*;
import AlberoBinario.*;
public class EsercizioUnoAlberoMonotonoCrescente {
    public static boolean verificaAlberoMonotonoCrescente(AlberoBinario a){
        if(a == null)throw new IllegalArgumentException("albero vuoto");
        //imposto il primo valore su quello della radice
        int valoreLivPrecedente = a.val();

        //inserisco nella coda i figli sinistro e destro della radice se esistono
        Queue<AlberoBinario> coda = new LinkedList<>();
        if(a.sinistro() != null)coda.add(a.sinistro());
        if(a.destro() != null)coda.add(a.destro());

        //faccio partire la visita in ampiezza dai figli di a
        while(!coda.isEmpty()){
            int size = coda.size();
            int sommaValoriLivelloAttuale = 0;
            for(int i = 0;i<size;i++){
                var nodo = coda.poll();
                sommaValoriLivelloAttuale += nodo.val();
                if(nodo.sinistro() != null)coda.add(nodo.sinistro());
                if(nodo.destro() != null)coda.add(nodo.destro());
            }
            //se trova un livello che è più piccolo o uguale al precedente returna false
            if(sommaValoriLivelloAttuale <= valoreLivPrecedente){
                return false;
            }
            valoreLivPrecedente = sommaValoriLivelloAttuale;
        }
        //se non ha trovato livelli più piccoli o uguali alla fine della visita returna true
        return true;
    }
}
