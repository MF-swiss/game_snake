package snake;

/**
 * Diese Klasse repräsentiert eine Koordinate auf einem Spielfeld.
 * Sie hält eine x- und eine y-Position, welche die Position eines Objekts
 * (z.B. eines Schlangensegments im Snake-Spiel) auf diesem Feld angeben.
 * 
 * @author Trage hier deinen Namen ein
 */
public class Coordinate {
	/**
     * Die x-Position der Koordinate.
     */
    int x;
    
    /**
     * Die y-Position der Koordinate.
     */
    int y;
    
    /**
     * Gibt die x-Position dieser Koordinate zurück.
     * 
     * @return Die x-Position der Koordinate.
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gibt die y-Position dieser Koordinate zurück.
     * 
     * @return Die y-Position der Koordinate.
     */
    public int getY() {
        return y;
    }
    
    // TODO Start Teilaufgabe 4
    // implementiere hier noch die Setter
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
    // TODO End Teilaufgabe 4
}



