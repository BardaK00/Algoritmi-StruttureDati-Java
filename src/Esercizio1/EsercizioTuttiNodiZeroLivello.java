package Esercizio1;
import AlberoBinario.*;

import java.util.LinkedList;
import java.util.Queue;

public class EsercizioTuttiNodiZeroLivello {
    public static boolean nodiZeroLiv(AlberoBinario a){
        if (a == null)return false;
        Queue<AlberoBinario> q = new LinkedList<>();
        q.add(a);
        while(!q.isEmpty()){
            boolean tuttiZero = true;
            int lunghezzaCoda = q.size();
            for(int i = 0 ;i<lunghezzaCoda;i++) {
                var nodo = q.poll();
                if (nodo.val() != 0) tuttiZero= false;
                if(nodo.sinistro() != null)q.add(nodo.sinistro());
                if(nodo.destro() != null)q.add(nodo.destro());

            }
            if(tuttiZero)return true;
        }
        return false;
    }
}
