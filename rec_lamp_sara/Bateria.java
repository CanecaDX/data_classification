package rec_lamp_sara;

public class Bateria {
    private int carga;

    public Bateria(int cargaInicial) {
        this.carga = cargaInicial;
    }

    public boolean temEnergia() {
        return this.carga > 0;
    }

    public void consumir() {
        if (temEnergia()) {
            this.carga -= 10;
            if (this.carga < 0) {
                this.carga = 0;
            }
        }
    }

    public int getCarga() {
        return carga;
    }
}
