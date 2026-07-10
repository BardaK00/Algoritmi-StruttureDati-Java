package Esercizio1.EserciziClaude2;
import AlberoBinario.*;
public class EsercizioUnoSommaAntenati {

    public static boolean aux(AlberoBinario a, int k){
       boolean[] trovato = {false};
       int sum = 0;
        esisteCamminoSommaS(a,k,trovato,sum);
       return trovato[0];
    }
    public static void esisteCamminoSommaS(AlberoBinario a, int k,boolean[] trovato,int sum) {
        if(a == null)return;
        sum += a.val();
        if(sum == k)trovato[0]=true;
        esisteCamminoSommaS(a.sinistro(),k,trovato,sum);
        esisteCamminoSommaS(a.destro(),k,trovato,sum);

    }
}
