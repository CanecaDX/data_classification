package rec_reservaSala_sara;

public class Professor {
    private String nome;
    private String siape;

    public Professor(String nome, String siape) {
        this.nome = nome;
        this.siape = siape;
    }

    public String getNome() {
        return nome;
    }

    public String getSiape() {
        return siape;
    }

    @Override
    public String toString() {
        return nome + " (SIAPE: " + siape + ")";
    }
}