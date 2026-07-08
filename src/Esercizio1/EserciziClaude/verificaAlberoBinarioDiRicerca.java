package Esercizio1.EserciziClaude;
import AlberoBinario.*;

public class verificaAlberoBinarioDiRicerca {
    public static boolean isValidBST(AlberoBinario a){
        return verificaRicorsiva(a,a.val(),a.val());
    }
    public static boolean verificaRicorsiva(AlberoBinario a,int max,int min){
        if(a == null)return true;
        if(a.val() > max || a.val() < min)return false;
        return verificaRicorsiva(a.sinistro(),a.val(),min) &&
                verificaRicorsiva(a.destro(),max,a.val());
    }
}
