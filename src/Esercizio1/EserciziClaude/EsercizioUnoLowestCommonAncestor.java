package Esercizio1.EserciziClaude;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoLowestCommonAncestor {

    public static int antenatoComune(AlberoBinario a, int k1, int k2){
        if(a == null)throw new IllegalArgumentException();
        AlberoBinario antenato =  verificaRicorsiva(a,k1,k2);
        return antenato.val();
    }

    public static AlberoBinario verificaRicorsiva(AlberoBinario a,int k1 ,int k2){
        if (a == null)return null;
        if(k1< a.val() && k2 < a.val())return verificaRicorsiva(a.sinistro(),k1,k2);
        if(k1> a.val() && k2 > a.val())return verificaRicorsiva(a.destro(),k1,k2);
        return a;
    }
}
