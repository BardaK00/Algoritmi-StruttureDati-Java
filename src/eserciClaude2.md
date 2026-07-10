# Esercizi su Alberi Binari (BST)
*Nuovi esercizi — ricorsione e visita in profondità (DFS)*

## Convenzioni comuni

Salvo diversa indicazione, per tutti gli esercizi seguenti si assume quanto segue.

**Interfaccia dell'albero:**

```java
public interface AlberoBinario {
    int val();
    AlberoBinario sinistro();
    AlberoBinario destro();
}
```

- Un albero vuoto è rappresentato dal valore `null`.
- Dove non diversamente specificato, l'albero è un albero binario di ricerca (BST): per ogni nodo, tutti i valori nel sottoalbero sinistro sono minori del valore del nodo, e tutti i valori nel sottoalbero destro sono maggiori. Alcuni esercizi si riferiscono invece a un generico "albero binario T", per cui la proprietà BST non è richiesta né garantita.
- I valori contenuti nei nodi sono numeri interi, tutti distinti tra loro, eventualmente anche negativi.
- Il livello (o profondità) della radice è convenzionalmente 0.

Per ciascun esercizio sono riportate solo la traccia e le eventuali specifiche aggiuntive necessarie, senza soluzione, pseudocodice o suggerimenti implementativi.

Rispetto alla scheda precedente, questi esercizi privilegiano la ricorsione e la visita in profondità (DFS); nessuno richiede una visita in ampiezza.

---

## Livello base
*Esercizi risolvibili con una singola visita ricorsiva in profondità.*

### Esercizio 1 — Massima differenza genitore-figlio

**Traccia.** Scrivere un metodo ricorsivo che calcoli la massima differenza in valore assoluto tra il valore di un nodo e il valore del proprio genitore diretto, considerando tutte le coppie genitore-figlio presenti nell'albero binario T.

**Specifiche aggiuntive.**
- Se T è vuoto oppure costituito dalla sola radice (nessuna coppia genitore-figlio), il metodo restituisce 0.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int maxDifferenzaGenitoreFiglio(AlberoBinario a)`

### Esercizio 2 — Somma massima di un cammino radice-foglia

**Traccia.** Scrivere un metodo ricorsivo che, dato un albero binario T con valori anche negativi, calcoli la somma massima ottenibile lungo un cammino che parte dalla radice e termina in una foglia.

**Specifiche aggiuntive.**
- Si assuma che T non sia mai vuoto.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int sommaMassimaRadiceFoglia(AlberoBinario a)`

### Esercizio 3 — Somma degli antenati di un nodo

**Traccia.** Dato un albero binario di ricerca T e un intero k presente in T, progettare un algoritmo ricorsivo che calcoli la somma dei valori di tutti gli antenati del nodo avente valore k, sfruttando la proprietà di ordinamento del BST per raggiungere il nodo senza visitare l'intero albero.

**Specifiche aggiuntive.**
- Si assuma che in T esista sempre esattamente un nodo con valore k.
- Per antenato di un nodo x si intende un qualunque nodo nel cammino dalla radice a x, x escluso.
- Se il nodo di valore k è la radice, il metodo restituisce 0 (nessun antenato).
- Il metodo restituisce un valore intero.
- Si richiede una complessità O(h), dove h è l'altezza dell'albero.
- Firma suggerita: `public static int sommaAntenati(AlberoBinario a, int k)`

---

## Livello intermedio
*Esercizi che richiedono di combinare informazioni provenienti da più sottoalberi o di propagare informazioni lungo la ricorsione.*

### Esercizio 4 — Cammino radice-foglia di somma data

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario T e un intero S, verifichi se esiste un cammino dalla radice a una foglia lungo il quale la somma dei valori dei nodi attraversati sia esattamente pari a S.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce false.
- Il metodo restituisce un valore booleano.
- Firma suggerita: `public static boolean esisteCamminoSommaS(AlberoBinario a, int S)`

### Esercizio 5 — Sottoalbero di somma massima

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario T, determini la somma più alta ottenibile considerando tutti i possibili sottoalberi di T, cioè tutti i sottoalberi radicati in un qualsiasi nodo di T e non solo nella radice.

**Specifiche aggiuntive.**
- Si consideri valido anche il sottoalbero vuoto, con somma convenzionalmente pari a 0.
- Se T è vuoto, il metodo restituisce 0.
- Il metodo restituisce un valore intero.
- Prestare attenzione a non ricalcolare più volte le stesse somme se si desidera una soluzione efficiente O(n).
- Firma suggerita: `public static int sommaMassimaSottoalbero(AlberoBinario a)`

### Esercizio 6 — Cammino radice-foglia strettamente crescente

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario di ricerca T, verifichi se esiste almeno un cammino dalla radice a una foglia lungo il quale i valori dei nodi sono strettamente crescenti scendendo verso la foglia.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce false.
- Se T è costituito dalla sola radice, il metodo restituisce true.
- Il metodo restituisce un valore booleano.
- Firma suggerita: `public static boolean esisteCamminoCrescente(AlberoBinario a)`

### Esercizio 7 — Sbilanciamento entro una soglia

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario di ricerca T e un intero non negativo delta, verifichi se, per ogni nodo di T avente entrambi i figli, la differenza in valore assoluto tra la somma dei valori del sottoalbero sinistro e la somma dei valori del sottoalbero destro non supera delta.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce true.
- Se in T non esiste alcun nodo con entrambi i figli, il metodo restituisce true.
- Il metodo restituisce un valore booleano.
- Prestare attenzione a non ricalcolare più volte le stesse somme se si desidera una soluzione efficiente O(n).
- Firma suggerita: `public static boolean sbilanciamentoEntroSoglia(AlberoBinario a, int delta)`

---

## Livello avanzato
*Esercizi che richiedono di propagare più informazioni contemporaneamente lungo la ricorsione, tipicamente restituendo da ogni chiamata più di un dato utile al chiamante.*

### Esercizio 8 — Conteggio efficiente dei nodi bilanciati in altezza

**Traccia.** Si definisca "bilanciato in altezza" un nodo per cui l'altezza del sottoalbero sinistro e quella del sottoalbero destro differiscono al più di 1 (si consideri l'altezza di un sottoalbero vuoto pari a -1). Progettare un algoritmo ricorsivo che calcoli il numero di nodi bilanciati in altezza presenti nell'albero binario T, in un'unica visita dell'albero.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce 0.
- Il metodo restituisce un valore intero.
- Si richiede una soluzione con complessità O(n): non è ammessa una soluzione che ricalcola l'altezza di uno stesso sottoalbero più volte durante la visita.
- Firma suggerita: `public static int contaNodiBilanciati(AlberoBinario a)`

### Esercizio 9 — Cammino massimo con valori dispari

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario T, calcoli il numero di nodi del cammino più lungo, non necessariamente passante per la radice né terminante in una foglia, i cui nodi abbiano tutti valore dispari.

**Specifiche aggiuntive.**
- Un cammino è una sequenza di nodi adiacenti nell'albero: può attraversare un nodo per poi scendere in due sottoalberi diversi, ma non può ripassare due volte per lo stesso nodo.
- Se T è vuoto oppure non contiene alcun nodo con valore dispari, il metodo restituisce 0.
- Il metodo restituisce un valore intero.
- Si richiede una soluzione con complessità O(n).
- Firma suggerita: `public static int camminoMassimoDispari(AlberoBinario a)`

### Esercizio 10 — Nodo baricentro

**Traccia.** Progettare un algoritmo ricorsivo che, dato un albero binario T, individui il nodo v tale che il numero di nodi contenuti nel sottoalbero radicato in v sia il più vicino possibile alla metà del numero totale di nodi di T, e ne restituisca il valore.

**Specifiche aggiuntive.**
- Si assuma che T non sia mai vuoto.
- Se più nodi sono ugualmente vicini alla metà del numero totale di nodi, è sufficiente restituire il valore di uno qualsiasi di essi.
- Il metodo restituisce un valore intero.
- Si richiede una soluzione con complessità O(n).
- Firma suggerita: `public static int nodoBaricentro(AlberoBinario a)`
