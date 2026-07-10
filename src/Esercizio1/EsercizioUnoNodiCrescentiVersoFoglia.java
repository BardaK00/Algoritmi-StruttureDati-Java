package Esercizio1;

import AlberoBinario.AlberoBinario;

public class EsercizioUnoNodiCrescentiVersoFoglia {
    public static boolean verificaNodiCrescenti(AlberoBinario a){
        if(a == null) return false;

        if(a.sinistro() == null && a.destro() == null ) return true;

        boolean sx = false;
        boolean dx = false;

        if(a.sinistro() != null && a.sinistro().val() > a.val()){
            sx = verificaNodiCrescenti(a.sinistro());
        }

        if(a.destro() != null && a.destro().val() > a.val()){
            dx = verificaNodiCrescenti(a.destro());
        }

        return sx || dx;

    }
}