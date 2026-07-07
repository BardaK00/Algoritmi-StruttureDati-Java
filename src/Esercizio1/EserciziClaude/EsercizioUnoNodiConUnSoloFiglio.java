package Esercizio1.EserciziClaude;
import AlberoBinario.*;
public class EsercizioUnoNodiConUnSoloFiglio {
    public static int contaNodiUnSoloFiglio(AlberoBinario a){
        if(a == null)return 0;

        int cont = 0;
        if (a.sinistro() != null && a.destro() == null)cont = 1;
        if(a.sinistro() == null && a.destro() != null)cont=1;

        return cont + contaNodiUnSoloFiglio(a.sinistro()) + contaNodiUnSoloFiglio(a.destro());
    }
}
