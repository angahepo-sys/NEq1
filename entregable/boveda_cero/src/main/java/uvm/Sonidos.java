package uvm;

import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.*;

public class Sonidos {
    public static void reproducirSFX(URL archivoSonido) {
        try {
            if (archivoSonido == null) return;
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivoSonido);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error al reproducir el audio: " + e.getMessage());
        }
    }
}