package uvm;

import java.awt.;
import java.util.Random;
import javax.swing.;

public class Obstaculo {
    private int x;
    private int y;
    private final int ancho = 60;
    private final int alto = 60;
    private final int velocidad = 10;
    private Image sprite;
    private Random random = new Random();

    public Obstaculo(int x, int y) {
        this.x = x;
        this.y = y;
        this.sprite = new ImageIcon(getClass().getResource("/pinchos.png")).getImage();
    }

    public void mover() {
        x -= velocidad;
        if (x + ancho < 0) {
            reiniciarPosicion();
        }
    }

    public void reiniciarPosicion() {
        x = 1920 + random.nextInt(500);
    }

    public void dibujar(Graphics g) {
        if (sprite != null) {
            g.drawImage(sprite, x, y, ancho, alto, null);
        } else {
            g.setColor(Color.RED);
            g.fillRect(x, y, ancho, alto);
        }
    }

    public Rectangle getLimites() {
        return new Rectangle(x, y, ancho, alto);
    }
}