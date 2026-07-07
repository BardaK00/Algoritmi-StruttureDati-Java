package Esercizio1;

import AlberoBinario.*;

public class EsercizioUnoContatore {

    public static int contaNodiPariFigliDispari(AlberoBinario a) {
        if(a == null) return 0;
        int counter = 0;

        if(a.val() % 2 == 0) {
            if ((a.sinistro() != null && a.sinistro().val() % 2 != 0)
                    ||(a.destro() != null && a.destro().val() % 2 != 0))
                counter = 1;
        }

        return counter + contaNodiPariFigliDispari(a.sinistro()) + contaNodiPariFigliDispari(a.destro());
    }

    static void main() {
        var n6 = new AlberoBinarioImpl(null, null, 3);
        var n5 = new AlberoBinarioImpl(null, null, 4);
        var n4 = new AlberoBinarioImpl(null, null, 9);
        var n3 = new AlberoBinarioImpl(null, n6, 12);
        var n2 = new AlberoBinarioImpl(n4, n5, 14);
        var nuovaRadice = new AlberoBinarioImpl(n2, n3, 8);

        System.out.println(contaNodiPariFigliDispari(nuovaRadice));

    }
}