package Esercizio1.EserciziClaude2;
import AlberoBinario.*;

public class EsercizioUnoCamminoPariAdS {
    public static int massimaDifferenza(AlberoBinario a){
        int[] oldMax = {Integer.MIN_VALUE};
        verificaRicorsiva(a,oldMax);
        if(oldMax[0] == Integer.MIN_VALUE)return 0;
        return oldMax[0];
    }

    public static void verificaRicorsiva(AlberoBinario a,int[] oldMax){
        if (a == null) return;
        if (a.sinistro() != null) {
            oldMax[0] = Math.max(oldMax[0], Math.abs(a.val() - a.sinistro().val()));
        }
        if (a.destro() != null) {
            oldMax[0] = Math.max(oldMax[0], Math.abs(a.val() - a.destro().val()));
        }
        verificaRicorsiva(a.sinistro(), oldMax);
        verificaRicorsiva(a.destro(), oldMax);
    }

}

