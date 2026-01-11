package parking;

import java.util.concurrent.atomic.AtomicInteger;

/*
 * Parking automat sa jedinstvenim ID-om.
 * Sluzi za naplatu parkiranja vozilima prema tarifniku.
 */
public class ParkingAutomat {
    
    // Brojac za generisanje jedinstvenih ID-ova
    private static final AtomicInteger brojac = new AtomicInteger(0);
    
    private final int identifikator;
    private Tarifnik aktivniTarifnik;
    private int ukupnoNaplaceno;
    
    // Javni konstruktor - dodeljuje automatski ID
    public ParkingAutomat() {
        this.identifikator = brojac.incrementAndGet();
        this.aktivniTarifnik = null;
        this.ukupnoNaplaceno = 0;
    }
    
    // Privatni konstruktor za kreiranje kopije
    private ParkingAutomat(int noviId) {
        this.identifikator = noviId;
        this.aktivniTarifnik = null;
        this.ukupnoNaplaceno = 0;
    }
    
    public int getId() {
        return identifikator;
    }
    
    // Postavlja tarifnik i resetuje iznos
    public synchronized void setTarifnik(Tarifnik t) throws ParkingException {
        if (t == null) {
            throw new ParkingException("Tarifnik ne moze biti null!");
        }
        this.aktivniTarifnik = t;
        this.ukupnoNaplaceno = 0;
    }
    
    public synchronized Tarifnik getTarifnik() {
        return aktivniTarifnik;
    }
    
    // Pravi novu kopiju automata sa novim ID-om i nultim iznosom
    public ParkingAutomat napraviKopiju() {
        return new ParkingAutomat(brojac.incrementAndGet());
    }
    
    // Naplacuje parkiranje za dato vozilo i broj sati
    public synchronized int naplatiParkiranje(Tarifirano v, int sati) throws ParkingException {
        
        if (aktivniTarifnik == null) {
            throw new ParkingException("Automat #" + identifikator + 
                ": nema postavljenog tarifnika!");
        }
        
        if (sati <= 0) {
            throw new ParkingException("Automat #" + identifikator + 
                ": broj sati mora biti veci od 0, prosledjeno: " + sati);
        }
        
        int zonaVozila = v.getTarifnaZona();
        
        int cenaPoSatu;
        try {
            cenaPoSatu = aktivniTarifnik.getCena(zonaVozila);
        } catch (ParkingException ex) {
            throw new ParkingException("Automat #" + identifikator + 
                ": zona " + zonaVozila + " nije u opsegu (max zona: " + 
                (aktivniTarifnik.getBrojZona() - 1) + ")");
        }
        
        int zaPlacanje = cenaPoSatu * sati;
        ukupnoNaplaceno += zaPlacanje;
        
        return zaPlacanje;
    }
    
    public synchronized int getNaplaceniIznos() {
        return ukupnoNaplaceno;
    }
    
    // Format: id(iznos)
    @Override
    public synchronized String toString() {
        return identifikator + "(" + ukupnoNaplaceno + ")";
    }
}
