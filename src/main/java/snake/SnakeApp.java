package snake;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

/**
 * Die Hauptklasse der Snake-Anwendung, die das Spiel initialisiert und anzeigt.
 * Diese Klasse setzt das Spiel auf, indem sie ein Fenster erstellt, das Spielfeld
 * hinzufügt und ein Anwendungssymbol (Icon) festlegt. Sie implementiert das Runnable-Interface,
 * um eine bessere Integration mit der EventQueue für die GUI zu ermöglichen.
 * 
 * @author Trage hier deinen Namen ein
 */
public class SnakeApp implements Runnable{

	/**
     * Der Einstiegspunkt der Anwendung.
     *
     * @param args Die Befehlszeilenargumente, die der Anwendung übergeben wurden (nicht verwendet).
     */
	public static void main(String[] args) {
		EventQueue.invokeLater(new SnakeApp());
	}

	/**
     * Wird aufgerufen, wenn die Anwendung gestartet wird.
     * <p>
     * Initialisiert das Hauptfenster der Anwendung, setzt Titel, Größe, Schließoperation 
     * und das Spielfeld. Ausserdem wird das Fenster zentriert und sichtbar gemacht.
     * </p>
     */
	@Override
	public void run() {
		// TODO Start Teilaufgabe 1
          JFrame frame = new JFrame("Snake");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setResizable(false);

          GameBoard board = new GameBoard(600, 600, 25);
          frame.add(board);

          frame.setIconImage(createIcon());
          frame.pack();
          frame.setLocationRelativeTo(null);
          frame.setVisible(true);
		// TODO End Teilaufgabe 1
	}
	
	/**
     * Erstellt ein Symbolbild für die Anwendung, welches im Titelbalken des Fensters angezeigt.
     *
     * @return Ein Image-Objekt, das das Anwendungssymbol darstellt.
     */
	private  Image createIcon() {
        BufferedImage icon = new BufferedImage(16, 16, BufferedImage.TYPE_INT_RGB);
        Graphics g = icon.getGraphics();
        // TODO Start Teilaufgabe 2
          g.setColor(Color.black);
          g.fillRect(0, 0, 16, 16);
          g.setColor(Color.green);
          g.fillRect(2, 2, 12, 12);
          g.setColor(Color.red);
          g.fillRect(11, 5, 2, 2);
          g.dispose();
        // TODO End Teilaufgabe 2
        return icon;
    }
}