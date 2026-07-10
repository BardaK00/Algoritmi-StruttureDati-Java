package Esercizio1;
import AlberoBinario.*;
public class EsercizioUnoNodoSopraLaMedia {
    public static boolean verificaMedia(AlberoBinario a){
        if (a == null)return true;
        if (a.sinistro() == null && a.destro() == null)
            return true;

        double media = (double)(sommaNodi(a.sinistro()) + sommaNodi(a.destro()))
                / (numeroNodi(a.sinistro()) + numeroNodi(a.destro()));

        boolean rispettasx = verificaMedia(a.sinistro());
        boolean rispettadx = verificaMedia(a.destro());
        return a.val() > media && rispettasx && rispettadx;
    }

    private static int sommaNodi(AlberoBinario a){
        if (a == null)return 0;
        int cont = a.val();
        return cont + sommaNodi(a.sinistro()) + sommaNodi(a.destro());
    }

    private static int numeroNodi(AlberoBinario a){
        if (a == null)return 0;
        int cont = 1;
        return cont + numeroNodi(a.sinistro()) + numeroNodi(a.destro());
    }

}
