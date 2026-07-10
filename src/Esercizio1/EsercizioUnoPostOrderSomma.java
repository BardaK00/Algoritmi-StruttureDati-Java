package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoPostOrderSomma {
    public static int sommaMassimaSottoalbero(AlberoBinario a){
        int[] res = {0};
        trovaSommaMassimaRicorsiva(a,res);
        return res[0];
    }
    private static int trovaSommaMassimaRicorsiva(AlberoBinario a, int[] res){
        if(a == null)return 0;
        int sommasx = trovaSommaMassimaRicorsiva(a.sinistro(),res);
        int sommadx = trovaSommaMassimaRicorsiva(a.destro(),res);

        int mio = a.val() + sommasx +sommadx;
        if (mio > res[0])res[0] = mio;

        return mio;
        }

}
