package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoEntrambiFigliCondizioni {
    public static boolean verifica(AlberoBinario a){
        if (a == null)return true;

        if(a.sinistro() != null && a.destro() != null){
            if(a.val() % 2 == 0){
                return verificaSottoAlbero(a.sinistro(),0) && verifica(a.sinistro()) && verifica(a.destro());
            }
            else{
                return verificaSottoAlbero(a.destro(),1) && verifica(a.destro()) && verifica(a.sinistro());
            }
        }
        return verifica(a.sinistro()) && verifica(a.destro());
    }

    private static boolean verificaSottoAlbero(AlberoBinario a, int mod){
        if(a == null)return false;
        if(a.val() % 2 == mod)return true;
        return verificaSottoAlbero(a.sinistro(),mod) || verificaSottoAlbero(a.destro(),mod);
    }
}
