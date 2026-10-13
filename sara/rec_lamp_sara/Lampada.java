package rec_lamp_sara;

public class Lampada {
    private boolean acesa;
    private Bateria bateria;

    public Lampada(Bateria bateria) {
        this.bateria = bateria;
        this.acesa = false;
    }

    public void atualizarEstado(boolean ligado) {
        if (ligado && bateria != null && bateria.temEnergia()) {
            this.acesa = true;
            bateria.consumir();
        } else {
            this.acesa = false;
        }
    }

    public boolean isAcesa() {
        return acesa;
    }
}
