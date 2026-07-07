package Esercizio1;
import AlberoBinario.*;
public class EsercizioUnoVerificaLivelli {
    public static boolean verifica(AlberoBinario a,int livelloMax){
        if (a == null)return false;
        return verificaRicorsivo(a,livelloMax,0);
    }

    public static boolean verificaRicorsivo(AlberoBinario a, int livMax,int liv){
        //base case
        if (a == null)return false;
        if(liv >= livMax)return false;
        if(a.sinistro() == null && a.destro() == null)return false; //nodo foglia

        //istanzio variabile per la somma dei figli per evitare il NullPointerException
        int sum = 0;

        //se la somma è minore del nodo attuale non foglia return true
        if(a.sinistro() != null)sum+=a.sinistro().val();
        if(a.destro() != null)sum+=a.destro().val();
        if(sum < a.val())return true;

        //sennò verifica ricorsivamente
        return verificaRicorsivo(a.sinistro(),livMax,liv+1) || verificaRicorsivo(a.destro(),livMax,liv+1);

    }

    public static boolean verificaRicorsivamenteSottoAlbero(AlberoBinario a, int livMax,int liv){
        if(a == null)return false;
        if(liv >= livMax) return false;
        if(a.sinistro() == null && a.destro() == null)return false;

        int sumSx = sommaNodiSottoAlbero(a.sinistro());
        int sumDx =  sommaNodiSottoAlbero(a.destro());
        if(a.val()>(sumSx + sumDx ))return true;

        return verificaRicorsivamenteSottoAlbero(a.sinistro(),livMax,liv+1) || verificaRicorsivamenteSottoAlbero(a.destro(),livMax,liv+1);
    }

    private static int sommaNodiSottoAlbero(AlberoBinario a){
        if(a == null)return 0;
        int sum = 0;
        sum = a.val();
        return sum + sommaNodiSottoAlbero(a.sinistro())+sommaNodiSottoAlbero(a.destro());

    }
}
