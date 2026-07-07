# Esercizi su Alberi Binari di Ricerca (BST)
*Algoritmi e Strutture Dati*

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
- I nodi rispettano la proprietà di albero binario di ricerca: per ogni nodo, tutti i valori contenuti nel sottoalbero sinistro sono minori del valore del nodo, e tutti i valori contenuti nel sottoalbero destro sono maggiori.
- I valori contenuti nei nodi sono numeri interi, tutti distinti tra loro.
- Il livello (o profondità) della radice è convenzionalmente 0.

Per ciascun esercizio sono riportate solo la traccia e le eventuali specifiche aggiuntive necessarie, senza soluzione, pseudocodice o suggerimenti implementativi.

---

## Livello base
*Esercizi risolvibili con una singola visita in profondità o in ampiezza.*

### Esercizio 1 — Nodi con un solo figlio

**Traccia.** Scrivere un metodo ricorsivo che, dato un albero binario di ricerca T, calcoli e restituisca il numero di nodi di T che possiedono esattamente un figlio, cioè hanno il sottoalbero sinistro oppure il sottoalbero destro, ma non entrambi.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce 0.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int contaNodiUnSoloFiglio(AlberoBinario a)`

### Esercizio 2 — Livello più popoloso

**Traccia.** Progettare un algoritmo iterativo che, mediante visita in ampiezza con l'uso di una coda, determini qual è il livello dell'albero binario di ricerca T che contiene il maggior numero di nodi. Se più livelli condividono il numero massimo di nodi, l'algoritmo deve restituire il primo di essi, cioè quello più vicino alla radice.

**Specifiche aggiuntive.**
- Si assuma che T non sia mai vuoto.
- I livelli si numerano a partire da 0 (la radice è al livello 0).
- Il metodo restituisce un valore intero, corrispondente al numero del livello individuato.
- Firma suggerita: `public static int livelloConPiuNodi(AlberoBinario a)`

### Esercizio 3 — Foglie negative

**Traccia.** Progettare un algoritmo iterativo che, utilizzando esplicitamente una pila e senza fare uso della ricorsione, calcoli il numero di foglie dell'albero binario di ricerca T aventi valore negativo.
**Aggiunta** Riscrivere l'algoritmo utilizzando la visita in profondità

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce 0.
- Una foglia è un nodo privo sia del sottoalbero sinistro sia del sottoalbero destro.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int contaFoglieNegative(AlberoBinario a)`


---

## Livello intermedio
*Esercizi che richiedono di combinare informazioni provenienti da più livelli o da più sottoalberi.*

### Esercizio 4 — Somme dei livelli crescenti

**Traccia.** Scrivere un metodo iterativo che, mediante visita in ampiezza, verifichi se, scendendo nell'albero binario di ricerca T livello dopo livello, la somma dei valori dei nodi presenti a ciascun livello cresce in modo strettamente monotono: cioè se, per ogni livello i, la somma dei valori dei nodi al livello i+1 è strettamente maggiore della somma dei valori dei nodi al livello i.

**Specifiche aggiuntive.**
- Se T è vuoto oppure costituito dalla sola radice, il metodo restituisce true.
- Il metodo restituisce un valore booleano.
- Firma suggerita: `public static boolean sommeLivelliCrescenti(AlberoBinario a)`

### Esercizio 5 — Nodo sbilanciato verso sinistra

**Traccia.** Progettare un algoritmo ricorsivo che individui un nodo dell'albero binario di ricerca T, avente entrambi i figli, tale che la somma di tutti i valori contenuti nel suo sottoalbero sinistro sia strettamente maggiore della somma di tutti i valori contenuti nel suo sottoalbero destro, e ne restituisca il valore. Se nessun nodo di T soddisfa questa proprietà, l'algoritmo restituisce -1.

**Specifiche aggiuntive.**
- Si assuma che tutti i valori contenuti in T siano non negativi, in modo che -1 possa essere usato come valore convenzionale per indicare l'assenza di un nodo che soddisfi la proprietà richiesta.
- Se più nodi soddisfano la proprietà richiesta, è sufficiente restituire il valore di uno qualsiasi di essi.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int nodoSbilanciato(AlberoBinario a)`

### Esercizio 6 — Discendenti pari di un nodo

**Traccia.** Dato un albero binario di ricerca T e un intero k presente in T, progettare un algoritmo che calcoli il numero di discendenti con valore pari del nodo avente valore k. L'algoritmo deve sfruttare la proprietà di ordinamento del BST per individuare il nodo di valore k senza dover visitare l'intero albero.

**Specifiche aggiuntive.**
- Si assuma che in T esista sempre esattamente un nodo con valore k.
- Per discendente di un nodo x si intende un qualunque nodo appartenente al sottoalbero sinistro o al sottoalbero destro di x (x escluso).
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int discendentiPari(AlberoBinario a, int k)`

### Esercizio 7 — Foglie del livello di somma massima

**Traccia.** Progettare un algoritmo che individui, mediante visita in ampiezza, il livello dell'albero binario di ricerca T con la somma dei valori più alta e, successivamente, mediante visita in profondità, calcoli il numero complessivo di foglie discendenti da tutti i nodi di quel livello.

**Specifiche aggiuntive.**
- Si assuma che T non sia vuoto.
- In caso di parità tra più livelli, si consideri il primo che raggiunge la somma massima, cioè quello più vicino alla radice.
- Un nodo del livello individuato che sia esso stesso una foglia va contato come proprio discendente.
- Il metodo restituisce un valore intero.
- Firma suggerita: `public static int foglieDelLivelloMassimo(AlberoBinario a)`

---

## Livello avanzato
*Esercizi che richiedono di ragionare su proprietà globali dell'albero, spesso sfruttando esplicitamente la struttura del BST.*

### Esercizio 8 — Validazione corretta di un BST

**Traccia.** Un algoritmo scorretto, spesso proposto per errore, verifica se un albero binario è un albero binario di ricerca controllando soltanto, per ogni nodo, che il figlio sinistro (se presente) abbia valore minore del nodo stesso e che il figlio destro (se presente) abbia valore maggiore. Progettare invece un algoritmo efficiente e corretto, eseguito in un'unica visita dell'albero, che verifichi se un albero binario T, con valori interi tutti distinti, è effettivamente un albero binario di ricerca valido: cioè se, per ogni nodo, tutti i valori contenuti nel sottoalbero sinistro sono minori del valore del nodo e tutti i valori contenuti nel sottoalbero destro sono maggiori del valore del nodo, e non solamente rispetto ai figli diretti.

**Specifiche aggiuntive.**
- Se T è vuoto, il metodo restituisce true.
- Il metodo restituisce un valore booleano.
- Si richiede una soluzione con complessità O(n), dove n è il numero di nodi di T.
- Firma suggerita: `public static boolean isBSTValido(AlberoBinario a)`

### Esercizio 9 — Antenato comune più vicino

**Traccia.** Dati un albero binario di ricerca T e due interi distinti k1 e k2, entrambi presenti in T, progettare un algoritmo efficiente che determini il valore dell'antenato comune più vicino (Lowest Common Ancestor) ai due nodi aventi rispettivamente valore k1 e k2, sfruttando la proprietà di ordinamento del BST per evitare di visitare l'intero albero.

**Specifiche aggiuntive.**
- Si assuma k1 diverso da k2 e che entrambi i valori siano presenti in T.
- Un nodo può essere considerato antenato di se stesso: ad esempio, se il nodo di valore k1 è antenato del nodo di valore k2, l'antenato comune più vicino è il nodo di valore k1.
- Il metodo restituisce un valore intero, corrispondente al valore del nodo antenato comune individuato.
- Si richiede una complessità O(h), dove h è l'altezza dell'albero.
- Firma suggerita: `public static int antenatoComune(AlberoBinario a, int k1, int k2)`

### Esercizio 10 — Coppia di nodi con somma data

**Traccia.** Progettare un algoritmo che, dato un albero binario di ricerca T e un intero S, determini se esistono due nodi distinti di T i cui valori sommati siano esattamente pari a S.

**Specifiche aggiuntive.**
- Il metodo restituisce un valore booleano.
- Si richiede una soluzione con complessità O(n) nel numero di nodi (non è ammessa una soluzione O(n²) che confronti tutte le coppie di nodi).
- È possibile utilizzare strutture dati ausiliarie, purché la complessità complessiva in tempo resti O(n).
- Firma suggerita: `public static boolean esisteCoppiaSommaS(AlberoBinario a, int S)`





# Esercizi su Alberi Binari di Ricerca (BST)

Esercizi in stile prova d'esame, in ordine di difficoltà crescente.

---

## Esercizio 1 — Foglie oltre una soglia

Scrivere un metodo che, dato un albero binario di ricerca T e un intero k, restituisca il numero di nodi foglia il cui valore è strettamente maggiore di k.

**Specifiche:** la funzione ha firma `public static int contaFoglie(AlberoBinario a, int k)`. Se l'albero è vuoto, restituire 0. I valori dei nodi sono interi qualsiasi.

---

## Esercizio 2 — Livello con somma pari

Progettare un algoritmo che, dato un albero binario di ricerca T, restituisca `true` se e solo se esiste almeno un livello dell'albero in cui la somma dei valori dei nodi è un numero pari e diverso da zero.

**Specifiche:** la firma è `public static boolean livelloSommaPari(AlberoBinario a)`. Il livello della radice è 0. Se l'albero è vuoto, restituire `false`. Si suggerisce l'uso di una visita in ampiezza con coda.

---

## Esercizio 3 — Nodi con entrambi i figli concordi

Scrivere un metodo che, dato un albero binario T, restituisca il numero di nodi interni aventi esattamente due figli, tali che entrambi i figli abbiano la stessa parità del padre (tutti e tre pari, oppure tutti e tre dispari).

**Specifiche:** firma `public static int contaConcordi(AlberoBinario a)`. Albero vuoto → 0.

---

## Esercizio 4 — Valore uguale alla profondità

Progettare un algoritmo che, dato un albero binario di ricerca T, verifichi se esiste almeno un nodo il cui valore coincide con il proprio livello di profondità (radice a livello 0).

**Specifiche:** firma `public static boolean valoreUgualeLivello(AlberoBinario a)`. Restituire `true` alla prima occorrenza trovata, `false` altrimenti.

---

## Esercizio 5 — Livelli oltre la soglia con almeno due foglie

Scrivere un metodo che, dato un albero binario T e un intero `lv`, restituisca `true` se e solo se esiste almeno un livello strettamente maggiore di `lv` contenente almeno due nodi foglia.

**Specifiche:** firma `public static boolean verificaFoglieLivello(AlberoBinario a, int lv)`. Il livello della radice è 0. Albero vuoto → `false`.

---

## Esercizio 6 — Nodo maggiore del proprio sottoalbero sinistro

Progettare un algoritmo che, dato un albero binario T, restituisca il numero di nodi il cui valore è strettamente maggiore della somma di tutti i valori del proprio sottoalbero sinistro (considerando che un sottoalbero vuoto ha somma 0, in tal caso il nodo va conteggiato solo se il suo valore è positivo).

**Specifiche:** firma `public static int contaNodiDominanti(AlberoBinario a)`. Albero vuoto → 0. Prestare attenzione a non ricalcolare più volte le stesse somme se si desidera una soluzione efficiente.

---

## Esercizio 7 — Antenati con valore multiplo

Scrivere un metodo che, dato un albero binario T, restituisca `true` se e solo se esiste almeno un nodo foglia con valore diverso da zero tale che tutti i suoi antenati abbiano un valore multiplo del valore della foglia.

**Specifiche:** firma `public static boolean antenatiMultipli(AlberoBinario a)`. Se l'albero è costituito dalla sola radice, restituire `false`. Suggerimento implicito: valutare quali informazioni propagare durante la discesa ricorsiva.

---

## Esercizio 8 — Livello di massima ampiezza entro un limite

Progettare un algoritmo che, dato un albero binario T e un intero `k`, restituisca l'indice del livello (compreso tra 0 e k) contenente il maggior numero di nodi. In caso di parità, restituire il livello più vicino alla radice. Se l'albero è vuoto, restituire -1.

**Specifiche:** firma `public static int livelloMassimaAmpiezza(AlberoBinario a, int k)`. I livelli oltre `k` non vanno considerati.

---

## Esercizio 9 — Verifica BST completa su intervallo

Scrivere un metodo che, dato un albero binario T (non necessariamente di ricerca) e due interi `min` e `max`, restituisca `true` se e solo se T è un albero binario di ricerca valido e tutti i suoi valori sono compresi nell'intervallo [min, max].

**Specifiche:** firma `public static boolean verificaBSTIntervallo(AlberoBinario a, int min, int max)`. Attenzione: verificare solo i confronti padre-figlio non è sufficiente per garantire la proprietà BST; la verifica deve valere per interi sottoalberi. Albero vuoto → `true`.
