package rec_lamp_sara;

import java.util.ArrayList;
import java.util.List;

public class Interruptor {
    private List<Lampada> lampadasConectadas;
    private boolean ligado;

    public Interruptor() {
        this.lampadasConectadas = new ArrayList<>();
        this.ligado = false;
    }

    public void adicionarLampada(Lampada l) {
        this.lampadasConectadas.add(l);
    }

    public void ligar() {
        this.ligado = true;
        notificarLampadas();
    }

    public void desligar() {
        this.ligado = false;
        notificarLampadas();
    }

    private void notificarLampadas() {
        for (Lampada l : lampadasConectadas) {
            l.atualizarEstado(this.ligado);
        }
    }

    public boolean isLigado() {
        return ligado;
    }
}
