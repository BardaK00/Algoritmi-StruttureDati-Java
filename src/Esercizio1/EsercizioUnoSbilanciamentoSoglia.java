package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoSbilanciamentoSoglia {
    public static boolean isSbilanciato(AlberoBinario a,int delta){
        boolean [] sbilanciato = {true};
        verificaSbilanciamento(a,delta,sbilanciato);
        return sbilanciato[0];

    }

    public static int verificaSbilanciamento(AlberoBinario a,int delta, boolean [] s){
        if(a == null) return 0;
        int sommasx = verificaSbilanciamento(a.sinistro(),delta,s);
        int sommadx = verificaSbilanciamento(a.destro(),delta,s);

        if(a.sinistro() != null && a.destro() != null) {
            if (Math.abs(sommasx - sommadx) > delta) s[0] = false;
        }
        return a.val() + sommasx + sommadx;
    }
}
