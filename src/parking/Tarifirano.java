package parking;

/*
 * Interfejs koji definise mogucnost dohvatanja tarifne zone.
 * Svaki objekat koji implementira ovaj interfejs mora imati tarifnu zonu.
 */
public interface Tarifirano {
    
    // Metoda za dobijanje tarifne zone
    int getTarifnaZona();
}
