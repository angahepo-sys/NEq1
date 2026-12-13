package uvm;

public class BovedaRecursos {
    private int stamina = 100;
    private int salud = 100;
    private int puntaje = 0;

    // Se llama cada segundo o al moverse/forzar cerradura
    public synchronized void consumirStamina(int cantidad) {
        stamina = Math.max(0, stamina - cantidad);
    }

    // Recolección (+) al agarrar bebida.png
    public synchronized void recolectarBebida() {
        stamina = Math.min(100, stamina + 25);
        puntaje += 100;
    }

    // Obstáculo (-) al tocar pinchos.png
    public synchronized void recibirDano(int cantidad) {
        salud = Math.max(0, salud - cantidad);
        puntaje = Math.max(0, puntaje - 50);
    }

    public synchronized void sumarPuntosTiempo(int puntos) {
        puntaje += puntos;
    }

    public synchronized boolean estaDerrotado() {
        return salud <= 0 || stamina <= 0;
    }

    public synchronized int getStamina() { return stamina; }
    public synchronized int getSalud() { return salud; }
    public synchronized int getPuntaje() { return puntaje; }
}