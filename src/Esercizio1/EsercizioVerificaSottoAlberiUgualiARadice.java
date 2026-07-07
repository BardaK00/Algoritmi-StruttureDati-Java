package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioVerificaSottoAlberiUgualiARadice {
    public static boolean richiama(AlberoBinario a){
        if(a == null) return true;
        if(a.sinistro() != null || a.destro()!= null)
            if( verifica(a,a.val()))
                return true;
        return richiama(a.sinistro())|| richiama(a.destro());
    }
    public static boolean verifica(AlberoBinario a,int valoreA){
        if (a == null)return true;
        if(a.val()!= valoreA)return false;
        return verifica(a.sinistro(),valoreA) && verifica(a.destro(),valoreA);
    }
}
