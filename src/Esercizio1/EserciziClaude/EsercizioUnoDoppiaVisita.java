package Esercizio1.EserciziClaude;

import AlberoBinario.*;
import java.util.*;

public class EsercizioUnoDoppiaVisita {
    public static int livelloConValoriMaggiori(AlberoBinario a){
        if (a==null)throw new IllegalArgumentException();
        int livelloMax = 0;
        int valoreVecchioLivello = a.val(); //valore radice
        Queue<AlberoBinario> coda = new LinkedList<>();
        if(a.sinistro() != null)coda.add(a.sinistro());
        if(a.destro() != null)coda.add(a.destro());
        int livelloAttuale = 1;
        while(!coda.isEmpty()){
            int valoreLivelloAttuale = 0;
            int size = coda.size();
            for(int i = 0;i<size;i++){
                var nodo = coda.poll();
                if(nodo.sinistro() != null)coda.add(nodo.sinistro());
                if(nodo.destro() != null)coda.add(nodo.destro());
                valoreLivelloAttuale+=nodo.val();
            }
            if(valoreLivelloAttuale > valoreVecchioLivello){
                valoreVecchioLivello = valoreLivelloAttuale;
                livelloMax = livelloAttuale;
            }
            livelloAttuale ++;
        }
        return livelloMax;
    }

    public static int contaFoglieDalivello(AlberoBinario a, int livello){
        return verificaRicorsivo(a,livello,0);
    }
    public static int verificaRicorsivo(AlberoBinario a, int livello,int attuale){
        if(a == null)return 0;
        int cont = 0;
        if(a.sinistro() == null && a.destro()==null && attuale >= livello)cont = 1;
        return cont + verificaRicorsivo(a.sinistro(),livello,attuale+1) + verificaRicorsivo(a.destro(),livello,attuale+1);
    }
}
