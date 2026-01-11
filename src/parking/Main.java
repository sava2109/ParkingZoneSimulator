package parking;

/*
 * Glavni program - demonstracija parking sistema.
 */
public class Main {
    
    // Konfiguracija
    private static final String IME_ZONE = "Zona A";
    private static final int BR_AUTOMATA = 3;
    private static final long TSR = 500; // ms
    
    private static final int[] TARIFE = {120, 90, 60}; // cene za zone 0,1,2
    
    private static final long FAZA1 = 5000; // 5s
    private static final long FAZA2 = 5000; // 5s
    
    public static void main(String[] args) {
        
        System.out.println("*** PARKING SISTEM - SIMULACIJA ***\n");
        
        try {
            // Kreiraj tarifnik
            Tarifnik tar = new Tarifnik(TARIFE);
            System.out.println("Napravljen tarifnik: " + tar);
            
            // Kreiraj prototip automat
            ParkingAutomat proto = new ParkingAutomat();
            System.out.println("Prototip automat ID: " + proto.getId());
            
            // Kreiraj parking zonu
            AktivnaParkingZona pz = new AktivnaParkingZona(
                IME_ZONE, BR_AUTOMATA, TSR, proto);
            System.out.println("Kreirana zona: " + pz.getNaziv() + 
                " (" + BR_AUTOMATA + " automata)\n");
            
            // Otvori zonu
            System.out.println(">> Otvaranje zone...");
            pz.otvori(tar);
            System.out.println("Zona otvorena - simulacija pocinje.\n");
            
            // Cekaj fazu 1
            System.out.println("Cekanje " + (FAZA1/1000) + " sekundi...");
            Thread.sleep(FAZA1);
            
            // Prikazi stanje
            System.out.println("\n-- STANJE (faza 1) --");
            System.out.println(pz);
            System.out.println("Ukupno: " + pz.getUkupanNaplaceniIznos() + "\n");
            
            // Cekaj fazu 2
            System.out.println("Cekanje jos " + (FAZA2/1000) + " sekundi...");
            Thread.sleep(FAZA2);
            
            // Zatvori
            System.out.println("\n>> Zatvaranje zone...");
            pz.zatvori();
            System.out.println("Zona zatvorena.");
            
            // Prikazi finalno stanje
            System.out.println("\n-- FINALNO STANJE --");
            System.out.println(pz);
            System.out.println("Ukupno: " + pz.getUkupanNaplaceniIznos() + "\n");
            
            // Unisti
            System.out.println(">> Unistavanje zone...");
            pz.unisti();
            System.out.println("Zona unistena.\n");
            
            System.out.println("*** KRAJ SIMULACIJE ***");
            
        } catch (ParkingException e) {
            System.err.println("GRESKA: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Prekinuto: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
