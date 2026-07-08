package Esercizio1.EserciziClaude;
import AlberoBinario.*;
public class EsercizioUnoDiscendentiConValoreK {
    public static int DiscendentiPari(AlberoBinario a,int k){
        return verificaRicorsivo( a, k,false);
    }
    public static int verificaRicorsivo(AlberoBinario a, int k,boolean trovato){
        if (a == null)return 0;

        int cont = 0;
        if(!trovato) {
            if (a.val() < k) {
                System.out.println("maggiore scendo a destra");
                return verificaRicorsivo(a.destro(), k, trovato);
            }
            if (a.val() > k) {
                System.out.println("minore scendo a sinistra");
                return verificaRicorsivo(a.sinistro(), k, trovato);
            }
            if (a.val() == k) {
                trovato = true;
                return verificaRicorsivo(a.sinistro(), k, trovato) + verificaRicorsivo(a.destro(), k, trovato);
            }
        }

        if (a.val()%2==0)cont = 1;
        return cont+verificaRicorsivo(a.sinistro(),k,trovato)+verificaRicorsivo(a.destro(),k,trovato);
    }

    static void main() {
            // Sottoalbero destro di 15
            var n18 = new AlberoBinarioImpl(null, null, 18);
            var n14 = new AlberoBinarioImpl(null, null, 14);

            // Il nostro nodo k = 15
            // I suoi discendenti diretti e indiretti sono 14 e 18 (14 e 18 sono pari -> totale 2)
            var n15 = new AlberoBinarioImpl(n14, n18, 15);

            // Sottoalbero sinistro di 10
            var n3  = new AlberoBinarioImpl(null, null, 3);
            var n7  = new AlberoBinarioImpl(null, null, 7);
            var n5  = new AlberoBinarioImpl(n3, n7, 5);

            // Radice dell'albero
            var nuovaRadice = new AlberoBinarioImpl(n5, n15, 10);

            // Cerca k = 15. Discendenti pari: 14 e 18. Deve stampare 2.
            System.out.println(DiscendentiPari(nuovaRadice, 15));
        }
    }

