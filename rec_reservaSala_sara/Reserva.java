package rec_reservaSala_sara;

public class Reserva {
    private static int contadorId = 1; // Gera IDs únicos automaticamente (1, 2, 3...)
    private int id;
    private String data;
    private String horario;
    private Sala sala;
    private Professor professor;
    private StatusReserva status;

    public Reserva(String data, String horario, Sala sala, Professor professor) {
        this.id = contadorId++;
        this.data = data;
        this.horario = horario;
        this.sala = sala;
        this.professor = professor;
        this.status = StatusReserva.solicitada;
    }

    public int getId() {
        return id;
    }

    public Sala getSala() {
        return sala;
    }

    public Professor getProfessor() {
        return professor;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void confirmar() {
        this.status = StatusReserva.confirmada;
    }

    public void cancelar() {
        this.status = StatusReserva.cancelada;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] Prof: " + professor.getNome() + 
               " | Sala: " + sala.getNumero() + 
               " | Data: " + data + " (" + horario + ")" +
               " | Status: " + status;
    }
}