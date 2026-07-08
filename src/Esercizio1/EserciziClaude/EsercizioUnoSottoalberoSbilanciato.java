package Esercizio1.EserciziClaude;

import AlberoBinario.*;

public class EsercizioUnoSottoalberoSbilanciato {

    public static int sottoAlberoSbilanciato(AlberoBinario a){
        int[]risultato = {-1};
        verificaRicorsiva(a,risultato);
        return risultato[0];
    }
    public static int verificaRicorsiva(AlberoBinario a,int[] risultato){
        if(a == null)return 0;
        int sommasx = verificaRicorsiva(a.sinistro(),risultato);
        int sommadx = verificaRicorsiva(a.destro(),risultato);
        if(a.sinistro()!= null && a.destro()!=null && risultato[0] == -1){
            if(sommasx > sommadx)risultato[0] = a.val();
        }
        return a.val() + sommasx + sommadx;
    }


    static void main() {
        var n6 = new AlberoBinarioImpl(null, null, 30);
        var n5 = new AlberoBinarioImpl(null, null, 5);
        var n4 = new AlberoBinarioImpl(null, null, 3);
        var n3 = new AlberoBinarioImpl(null, n6, 25);
        var n2 = new AlberoBinarioImpl(n4, n5, 7);
        var nuovaRadice = new AlberoBinarioImpl(n2, n3, 8);

        System.out.println(sottoAlberoSbilanciato(nuovaRadice));
    }
}
