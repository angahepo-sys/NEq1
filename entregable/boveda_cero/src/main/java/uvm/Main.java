package uvm;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main {
    public static JFrame ventana;
    public static CardLayout layout;
    public static JPanel contenedor;

    public static void main(String[] args) {
        ventana = new JFrame("Bóveda Cero - Integrador E3");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(1080, 1920);
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);

        layout = new CardLayout();
        contenedor = new JPanel(layout);

        contenedor.add(new MenuInicio(), "MENU");
        ventana.add(contenedor);
        ventana.setVisible(true);
    }

    public static void iniciarPartida() {
        Juego panelJuego = new Juego();
        contenedor.add(panelJuego, "JUEGO");
        layout.show(contenedor, "JUEGO");
        panelJuego.requestFocusInWindow();
    }

    public static void volverAlMenu() {
        layout.show(contenedor, "MENU");
    }
}