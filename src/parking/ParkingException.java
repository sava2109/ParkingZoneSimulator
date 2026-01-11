package parking;

/*
 * Klasa izuzetka za parking sistem.
 * Sluzi za signaliziranje gresaka sa odgovarajucom porukom.
 */
public class ParkingException extends Exception {
    
    private static final long serialVersionUID = 1L;

    // Konstruktor sa porukom
    public ParkingException(String msg) {
        super(msg);
    }
    
    // Konstruktor sa porukom i uzrokom greske
    public ParkingException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
