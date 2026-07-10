package Esercizio1.EserciziClaude2;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoDifferenzaDs {
    public static int differenzaDs(AlberoBinario a){
        int[] somme  = {0,0};
        verificaRicorsiva(a,somme);
        return somme[1] - somme[0];
    }

    public static void verificaRicorsiva(AlberoBinario a, int[] somme){
        if(a==null)return;
        if(a.sinistro() != null)somme[0] += a.sinistro().val();
        if(a.destro() != null)somme[1] += a.destro().val();
        verificaRicorsiva(a.sinistro(),somme);
        verificaRicorsiva(a.destro(),somme);

    }

}
