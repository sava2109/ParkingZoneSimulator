package parking;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/*
 * Aktivna parking zona - upravlja automatima i simulira dolazak vozila.
 * 
 * Moguca stanja: NOVA -> AKTIVNA -> NEAKTIVNA -> UNISTENA
 */
public class AktivnaParkingZona {
    
    // Moguca stanja zone
    private enum Status { NOVA, AKTIVNA, NEAKTIVNA, UNISTENA }
    
    private final String ime;
    private final ParkingAutomat[] listaAutomata;
    private final long tsr; // srednje vreme izmedju dolazaka
    private final Random rng;
    
    private Status trenutniStatus;
    private Thread radnaNit;
    private final AtomicBoolean radSim;
    
    private final Object lock = new Object();
    
    // Konstruktor - kreira zonu sa zadatim parametrima
    public AktivnaParkingZona(String ime, int brAutomata, long tsr, 
            ParkingAutomat prototip) throws ParkingException {
        
        if (ime == null || ime.trim().isEmpty()) {
            throw new ParkingException("Ime zone mora biti definisano");
        }
        if (brAutomata <= 0) {
            throw new ParkingException("Broj automata mora biti > 0, dato: " + brAutomata);
        }
        if (tsr <= 0) {
            throw new ParkingException("Tsr mora biti > 0, dato: " + tsr);
        }
        if (prototip == null) {
            throw new ParkingException("Prototip automat ne sme biti null");
        }
        
        this.ime = ime;
        this.tsr = tsr;
        this.rng = new Random();
        this.trenutniStatus = Status.NOVA;
        this.radSim = new AtomicBoolean(false);
        
        // Popunjavanje niza automata kopijama prototipa
        this.listaAutomata = new ParkingAutomat[brAutomata];
        for (int i = 0; i < brAutomata; i++) {
            this.listaAutomata[i] = prototip.napraviKopiju();
        }
    }
    
    // Otvara zonu i postavlja tarifnik svim automatima
    public void otvori(Tarifnik tar) throws ParkingException {
        synchronized (lock) {
            if (trenutniStatus == Status.UNISTENA) {
                throw new ParkingException("Zona '" + ime + "' je unistena!");
            }
            if (trenutniStatus == Status.AKTIVNA) {
                throw new ParkingException("Zona '" + ime + "' je vec aktivna!");
            }
            if (tar == null) {
                throw new ParkingException("Tarifnik ne sme biti null");
            }
            
            // Postavi tarifnik svim automatima
            for (ParkingAutomat pa : listaAutomata) {
                pa.setTarifnik(tar);
            }
            
            trenutniStatus = Status.AKTIVNA;
            radSim.set(true);
            
            // Pokreni simulaciju
            radnaNit = new Thread(this::pokreniSimulaciju, "Sim-" + ime);
            radnaNit.start();
        }
    }
    
    // Zatvara zonu (moze se ponovo otvoriti)
    public void zatvori() throws ParkingException {
        synchronized (lock) {
            if (trenutniStatus == Status.UNISTENA) {
                throw new ParkingException("Zona '" + ime + "' je unistena!");
            }
            if (trenutniStatus != Status.AKTIVNA) {
                throw new ParkingException("Zona '" + ime + "' nije aktivna!");
            }
            radSim.set(false);
        }
        
        // Sacekaj da se nit zavrsi
        if (radnaNit != null) {
            try {
                radnaNit.interrupt();
                radnaNit.join(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        synchronized (lock) {
            trenutniStatus = Status.NEAKTIVNA;
        }
    }
    
    // Trajno unistava zonu
    public void unisti() throws ParkingException {
        synchronized (lock) {
            if (trenutniStatus == Status.UNISTENA) {
                throw new ParkingException("Zona '" + ime + "' je vec unistena!");
            }
            if (trenutniStatus == Status.AKTIVNA) {
                radSim.set(false);
            }
        }
        
        if (radnaNit != null && radnaNit.isAlive()) {
            try {
                radnaNit.interrupt();
                radnaNit.join(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        synchronized (lock) {
            trenutniStatus = Status.UNISTENA;
        }
    }
    
    // Racuna ukupan naplaceni iznos svih automata
    public int getUkupanNaplaceniIznos() {
        synchronized (lock) {
            int suma = 0;
            for (ParkingAutomat pa : listaAutomata) {
                suma += pa.getNaplaceniIznos();
            }
            return suma;
        }
    }
    
    public String getNaziv() {
        return ime;
    }
    
    // Simulira dolazak vozila - radi u posebnoj niti
    private void pokreniSimulaciju() {
        while (radSim.get() && !Thread.currentThread().isInterrupted()) {
            try {
                // Racunaj slucajni interval: (1 +/- 0.3) * tsr
                double mult = 0.7 + rng.nextDouble() * 0.6;
                long pauza = (long) (tsr * mult);
                
                Thread.sleep(pauza);
                
                if (!radSim.get()) break;
                
                // Uzmi tarifnik iz prvog automata
                Tarifnik tar;
                synchronized (lock) {
                    if (listaAutomata.length == 0 || listaAutomata[0].getTarifnik() == null) {
                        continue;
                    }
                    tar = listaAutomata[0].getTarifnik();
                }
                
                int maxZona = tar.getBrojZona();
                
                // Generisi slucajne parametre
                int zonaVozila = rng.nextInt(maxZona);
                int izabraniAutomat = rng.nextInt(listaAutomata.length);
                int trajanjeParkiranja = 1 + rng.nextInt(4);
                
                TarifiranoVozilo novoVozilo = new TarifiranoVozilo(zonaVozila);
                
                synchronized (lock) {
                    if (radSim.get()) {
                        try {
                            listaAutomata[izabraniAutomat].naplatiParkiranje(
                                novoVozilo, trajanjeParkiranja);
                        } catch (ParkingException ex) {
                            // Ignorisi gresku i nastavi
                        }
                    }
                }
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    // Format: ime(ukupno): automat1, automat2, ...
    @Override
    public String toString() {
        synchronized (lock) {
            StringBuilder sb = new StringBuilder();
            sb.append(ime).append("(").append(getUkupanNaplaceniIznos()).append("): ");
            
            for (int i = 0; i < listaAutomata.length; i++) {
                if (i > 0) sb.append(", ");
                sb.append(listaAutomata[i].toString());
            }
            return sb.toString();
        }
    }
}
