package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoSottofigliUnici {
    public static boolean trovaNodiDaVerificare(AlberoBinario a){
        if(a == null)return true;

        if(a.sinistro() == null && a.destro() != null){
            return verifica(a.destro(),1) && trovaNodiDaVerificare(a.destro());
        }
        if(a.destro() == null && a.sinistro() != null){
             return verifica(a.sinistro(),0) &&  trovaNodiDaVerificare(a.sinistro());
        }
        return trovaNodiDaVerificare(a.sinistro()) && trovaNodiDaVerificare(a.destro());
    }

    private static boolean verifica(AlberoBinario a,int mod){
        if(a == null)return false;
        if(a.val() % 2 == mod )return true;
        return verifica(a.sinistro(),mod) || verifica(a.destro(),mod);
    }
}
