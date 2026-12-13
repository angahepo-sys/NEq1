package uvm;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Juego extends JPanel implements ActionListener, KeyListener {
    private Timer reloj;
    private Image fondo;
    private BovedaRecursos recursos;
    private Jugador jugador;
    private Obstaculo pinchos;
    private Recolectable bebida;
    private boolean juegoTerminado = false;
    private int contadorTicks = 0;

    public Juego() {
        setFocusable(true);
        addKeyListener(this);

        fondo = new ImageIcon(getClass().getResource("/boveda-cero-256x240.png")).getImage();
        recursos = new BovedaRecursos();

        // Clases de entidades (coordenadas iniciales)
        jugador = new Jugador(200, 700);
        pinchos = new Obstaculo(900, 730);
        bebida = new Recolectable(600, 650);

        reloj = new Timer(20, this);
        reloj.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!juegoTerminado) {
            jugador.actualizar();
            pinchos.mover();
            bebida.mover();

            // Desgaste progresivo de stamina cada segundo
            contadorTicks++;
            if (contadorTicks >= 50) {
                recursos.consumirStamina(4);
                recursos.sumarPuntosTiempo(10);
                contadorTicks = 0;
            }

            // Colisión con obstáculo (-)
            if (jugador.getLimites().intersects(pinchos.getLimites())) {
                recursos.recibirDano(25);
                pinchos.reiniciarPosicion();
            }

            // Colisión con recolección (+) -> Reproduce puntaje.wav
            if (jugador.getLimites().intersects(bebida.getLimites())) {
                Sonidos.reproducirSFX(getClass().getResource("/Sonidos/puntaje.wav"));
                recursos.recolectarBebida();
                bebida.reiniciarPosicion();
            }

            // Verificar fin de juego (o si llega a una meta de puntos para ganar)
            if (recursos.estaDerrotado() || recursos.getPuntaje() >= 1000) {
                terminarJuego();
            }
        }
        repaint();
    }

    private void terminarJuego() {
        juegoTerminado = true;
        reloj.stop();
        Sonidos.reproducirSFX(getClass().getResource("/Sonidos/sonidoWinDerrota.wav"));

        String tituloFin = (recursos.getPuntaje() >= 1000) ? "¡Bóveda abierta! Ganaste." : "Fin del atraco.";
        String nombre = JOptionPane.showInputDialog(this, tituloFin + " Puntaje: " + recursos.getPuntaje() + "\nEscribe tu nombre para el tablero:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            TableroPuntajes.guardarScore(nombre.trim(), recursos.getPuntaje());
        }
        Main.volverAlMenu();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), null);

        jugador.dibujar(g);
        pinchos.dibujar(g);
        bebida.dibujar(g);

        // HUD en pantalla (Salud, Stamina y Score)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 26));
        g.drawString("SALUD: " + recursos.getSalud() + "%", 40, 50);
        g.drawString("STAMINA: " + recursos.getStamina() + "%", 300, 50);
        g.drawString("PUNTAJE: " + recursos.getPuntaje(), 600, 50);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            jugador.saltar();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) jugador.moverDerecha();
        if (e.getKeyCode() == KeyEvent.VK_LEFT) jugador.moverIzquierda();
        if (e.getKeyCode() == KeyEvent.VK_C) jugador.cambiarHermano();
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}