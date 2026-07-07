package Esercizio1;
import AlberoBinario.*;
public class EsercizioUnoProvaScritta {

    public static boolean verificaValori(AlberoBinario a){
        if(a == null)return true;

        if(a.sinistro() != null && a.sinistro().val() > a.val())return false;
        if(a.destro() != null && a.destro().val() < a.val())return false;

        return verificaValori(a.sinistro()) && verificaValori(a.destro());
    }

    static void main() {
        var cinque = new AlberoBinarioImpl(null,null,2);
        var quattro = new AlberoBinarioImpl(null,null,8);
        var tre = new AlberoBinarioImpl(null,null,6);
        var due = new AlberoBinarioImpl(cinque,null,16);
        var uno = new AlberoBinarioImpl(tre,quattro,7);
        var radice = new AlberoBinarioImpl(uno,due,10);

        System.out.println(verificaValori(radice));
    }
}
