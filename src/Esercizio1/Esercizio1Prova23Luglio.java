package Esercizio1;

import AlberoBinario.AlberoBinario;

import java.util.LinkedList;
import java.util.Queue;

public class Esercizio1Prova23Luglio {
    public static boolean verifica(AlberoBinario a, int la) {
        if (a == null) return false;
        Queue<AlberoBinario> coda = new LinkedList<>();
        coda.add(a);
        int livello = 0;
        while (!coda.isEmpty()) {
            int contatore = 0;
            int size = coda.size();
            for (int i = 0; i < size; i++) {
                var nodo = coda.poll();
                if (livello > la) {
                    if (nodo.val() == 0) contatore++;
                }
                if (nodo.sinistro() != null)
                    coda.add(nodo.sinistro());

                if (nodo.destro() != null)
                    coda.add(nodo.destro());
            }
            if (contatore >= 2) return true;
            livello++;
        }

        return false;
    }
}
