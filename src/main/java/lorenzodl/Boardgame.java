package lorenzodl;

public class Boardgame extends Game {

    private int numGiocatori;
    private int durataMedia; // minuti

    public Boardgame(String id,
                     String titolo,
                     int annoUscita,
                     int prezzo,
                     int numGiocatori,
                     int durataMedia) {

        super(id, titolo, annoUscita, prezzo);

        if (numGiocatori < 2 || numGiocatori > 10) {
            throw new IllegalArgumentException(
                    "Numero di giocatori non valido (min 2 max 10)"
            );
        }

        if (durataMedia <= 0) {
            throw new IllegalArgumentException(
                    "La durata media deve essere maggiore di 0"
            );
        }

        this.numGiocatori = numGiocatori;
        this.durataMedia = durataMedia;
    }

    public int getGiocatoriMinimi() {
        return numGiocatori;
    }

    public int getDurataMedia() {
        return durataMedia;
    }


}
