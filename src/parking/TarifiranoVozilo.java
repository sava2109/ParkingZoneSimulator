package parking;

/*
 * Klasa koja predstavlja vozilo sa odredjenom tarifnom zonom.
 */
public class TarifiranoVozilo implements Tarifirano {
    
    private final int zona;
    
    // Kreira vozilo sa zadatom zonom
    public TarifiranoVozilo(int zona) {
        this.zona = zona;
    }
    
    @Override
    public int getTarifnaZona() {
        return zona;
    }
    
    @Override
    public String toString() {
        return "Vozilo(zona=" + zona + ")";
    }
}
