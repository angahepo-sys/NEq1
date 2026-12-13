package uvm;

import java.awt.;
import java.util.Random;
import javax.swing.;

public class Recolectable {
    private int x;
    private int y;
    private final int ancho = 55;
    private final int alto = 55;
    private final int velocidad = 8;
    private Image sprite;
    private Random random = new Random();

    public Recolectable(int x, int y) {
        this.x = x;
        this.y = y;
        this.sprite = new ImageIcon(getClass().getResource("/bebida.png")).getImage();
    }

    public void mover() {
        x -= velocidad;
        if (x + ancho < 0) {
            reiniciarPosicion();
        }
    }

    public void reiniciarPosicion() {
        x = 1920 + random.nextInt(700);
        y = 550 + random.nextInt(180);
    }

    public void dibujar(Graphics g) {
        if (sprite != null) {
            g.drawImage(sprite, x, y, ancho, alto, null);
        } else {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, ancho, alto);
        }
    }

    public Rectangle getLimites() {
        return new Rectangle(x, y, ancho, alto);
    }
}