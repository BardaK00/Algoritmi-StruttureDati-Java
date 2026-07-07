package AlberoBinario;

public class AlberoBinarioImpl implements AlberoBinario{
    private AlberoBinario sx;
    private AlberoBinario dx;
    private int valore;

    public AlberoBinarioImpl(AlberoBinario s , AlberoBinario d, int v){
        sx = s;
        dx = d;
        valore = v;
    }
    @Override
    public int val() {
        return valore;
    }

    @Override
    public AlberoBinario sinistro() {
        return sx;
    }

    @Override
    public AlberoBinario destro() {
        return dx;
    }
}
