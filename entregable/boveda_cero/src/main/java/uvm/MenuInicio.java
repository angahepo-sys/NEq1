package uvm;

import java.awt.*;
import javax.swing.*;

public class MenuInicio extends JPanel {
    private Image fondo;

    public MenuInicio() {
        setLayout(new GridBagLayout());
        fondo = new ImageIcon(getClass().getResource("/boveda-cero-menu.jpeg")).getImage();

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 15, 20));
        panelBotones.setOpaque(false);

        JLabel titulo = new JLabel("BÓVEDA CERO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 54));
        titulo.setForeground(Color.WHITE);

        JButton btnJugar = crearBoton("JUGAR");
        JButton btnTablero = crearBoton("TABLERO DE PUNTAJES");
        JButton btnSalir = crearBoton("SALIR");

        btnJugar.addActionListener(e -> Main.iniciarPartida());

        btnTablero.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, TableroPuntajes.leerTop5(), "Mejores Puntajes", JOptionPane.INFORMATION_MESSAGE)
        );

        btnSalir.addActionListener(e -> System.exit(0));

        panelBotones.add(titulo);
        panelBotones.add(btnJugar);
        panelBotones.add(btnTablero);
        panelBotones.add(btnSalir);
        add(panelBotones);
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 24));
        btn.setFocusPainted(false);
        return btn;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fondo != null) {
            g.drawImage(fondo, 0, 0, getWidth(), getHeight(), null);
        }
    }
}