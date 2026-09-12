package rec_reservaSala_sara;

public class Sala {
    private String numero;
    private TipoSala tipo;
    private int capacidade;

    public Sala(String numero, TipoSala tipo, int capacidade) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidade = capacidade;
    }

    public String getNumero() {
        return numero;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    @Override
    public String toString() {
        return "Sala " + numero + " (" + tipo + ", Cap: " + capacidade + " pessoas)";
    }
}
