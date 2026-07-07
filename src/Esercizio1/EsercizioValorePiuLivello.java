package Esercizio1;
import AlberoBinario.*;
public class EsercizioValorePiuLivello {
    public static boolean valoreLivelloRic(AlberoBinario a){
        if(a == null)return false;
        return valoreLivello(a, 0, a.val());
    }
    public static boolean valoreLivello(AlberoBinario a, int liv, int radice){
        if(a == null)return false;
        if(a.sinistro() == null && a.destro() == null){
            if(a.val() + liv == radice ){
                return true;
            }
        }
        return valoreLivello(a.sinistro(),liv+1,radice) || valoreLivello(a.destro(),liv+1,radice);
        }



    static void main() {
        var n6 = new AlberoBinarioImpl(null, null, 3);
        var n5 = new AlberoBinarioImpl(null, null, 4);
        var n4 = new AlberoBinarioImpl(null, null, 9);
        var n3 = new AlberoBinarioImpl(null, n6, 12);
        var n2 = new AlberoBinarioImpl(n4, n5, 14);
        var nuovaRadice = new AlberoBinarioImpl(n2, n3, 8);

        System.out.println(valoreLivelloRic(nuovaRadice));

    }
}
