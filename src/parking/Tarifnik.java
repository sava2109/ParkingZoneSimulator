package parking;

import java.util.Arrays;

/*
 * Tarifnik - cuva cene parkiranja po zonama.
 * Indeks u nizu predstavlja broj zone.
 */
public class Tarifnik {
    
    private final int[] cene;
    
    // Konstruktor - prima niz cena za svaku zonu
    public Tarifnik(int[] cenePozOnama) throws ParkingException {
        if (cenePozOnama == null || cenePozOnama.length == 0) {
            throw new ParkingException("Cene ne mogu biti prazne ili null");
        }
        this.cene = Arrays.copyOf(cenePozOnama, cenePozOnama.length);
    }
    
    // Vraca ukupan broj zona
    public int getBrojZona() {
        return cene.length;
    }
    
    // Vraca cenu za odredjenu zonu
    public int getCena(int zona) throws ParkingException {
        if (zona < 0 || zona >= cene.length) {
            throw new ParkingException("Nepostojeca zona: " + zona + 
                ". Validne zone su od 0 do " + (cene.length - 1));
        }
        return cene[zona];
    }
    
    @Override
    public String toString() {
        return "Tarifnik: " + Arrays.toString(cene);
    }
}
