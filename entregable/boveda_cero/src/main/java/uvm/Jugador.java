package uvm;

import java.awt.;
import javax.swing.;

public class Jugador {
    private int x;
    private int y;
    private final int sueloY;
    private int velocidadY = 0;
    private boolean enElAire = false;
    private boolean esDemoledor = true;

    private final int ancho = 75;
    private final int alto = 75;

    private Image spriteDemoledor;
    private Image spriteNegociador;

    public Jugador(int x, int y) {
        this.x = x;
        this.y = y;
        this.sueloY = y;
        this.spriteDemoledor = new ImageIcon(getClass().getResource("/demoledor-15x15.png")).getImage();
        this.spriteNegociador = new ImageIcon(getClass().getResource("/negociador-15x15.png")).getImage();
    }

    public void actualizar() {
        if (enElAire) {
            y += velocidadY;
            velocidadY += 2; // Gravedad
            if (y >= sueloY) {
                y = sueloY;
                velocidadY = 0;
                enElAire = false;
            }
        }
    }

    public void saltar() {
        if (!enElAire) {
            velocidadY = -28;
            enElAire = true;
        }
    }

    public void moverDerecha() {
        if (x < 1750) {
            x += 25;
        }
    }

    public void moverIzquierda() {
        if (x > 20) {
            x -= 25;
        }
    }

    public void cambiarHermano() {
        esDemoledor = !esDemoledor;
    }

    public void dibujar(Graphics g) {
        Image spriteActual = esDemoledor ? spriteDemoledor : spriteNegociador;
        if (spriteActual != null) {
            g.drawImage(spriteActual, x, y, ancho, alto, null);
        } else {
            g.setColor(esDemoledor ? Color.ORANGE : Color.CYAN);
            g.fillRect(x, y, ancho, alto);
        }
    }

    public Rectangle getLimites() {
        return new Rectangle(x, y, ancho, alto);
    }
}