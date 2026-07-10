package Esercizio1;
import AlberoBinario.*;
import java.util.*;
public class EsercizioUnoCoppieDiNodi {
    public static List<AlberoBinario> coppieDiNodi(AlberoBinario a, int k ,int d){
        List <AlberoBinario> returnList = new ArrayList<>();
        Queue <AlberoBinario> coda = new LinkedList<>();
        coda.add(a);
        while(!coda.isEmpty()){
            int size = coda.size();
            int profNodo1 = 0;
            int profNodo2 = 0;
            for(int i = 0;i<size;i++) {
                profNodo1 ++;
                var nodo = coda.poll();
                if (nodo.sinistro() != null)coda.add(nodo.sinistro());
                if (nodo.destro() != null)coda.add(nodo.destro());

                for(int j = 0;j<size;j++){
                    var nodo2 = coda.poll();
                    profNodo2 ++;
                    if(Math.abs(nodo.val() - nodo2.val()) < k && Math.abs(profNodo1-profNodo2) < d){
                        returnList.add(nodo);
                        returnList.add(nodo2);
                    }
                }
            }
        }

        return returnList;
    }
}
