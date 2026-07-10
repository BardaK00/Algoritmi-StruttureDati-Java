package Esercizio1.EserciziClaude2;
import AlberoBinario.*;
public class EsercizioUnoSommaMassimaRadiceFoglia {
    public static int sommaMassimaRadiceFoglia(AlberoBinario a){
        if (a == null)return Integer.MIN_VALUE;
        if (a.sinistro() == null && a.destro() == null)return a.val();

        return a.val() + Math.max(sommaMassimaRadiceFoglia(a.sinistro()),sommaMassimaRadiceFoglia(a.destro()));
    }
}
