package lorenzodl;

public class Videogame  extends Game {
     enum Piattaforma {
        PC,
        PLAYSTATION5,
        XBOX,

    }
     Piattaforma piattaforma;

   private int OreDiGioco;
     enum Genere {
        SOULSLIKE,
        PUZZLE,
        ACTION,
         ADVENTURE,
         PLATFORM


    }
     Genere genere;

    protected Videogame(
            String id,
            String titolo,
            int annoUscita,
            int prezzo,
            Piattaforma piattaforma,
            int oreDiGioco,
            Genere genere
    ) {
        super(id, titolo, annoUscita, prezzo);

        if (piattaforma == null) {
            throw new IllegalArgumentException("La piattaforma non può essere null");
        }
        if (oreDiGioco <= 0) {
            throw new IllegalArgumentException("Le ore di gioco non possono essere minori o uguali a 0");
        }
        if (genere == null) {
            throw new IllegalArgumentException("Il genere non può essere null");
        }

        this.piattaforma = piattaforma;
        this.OreDiGioco = oreDiGioco;
        this.genere = genere;
    }


    public Piattaforma getPiattaforma() {
        return piattaforma;}



    public Genere getGenere() {
        return genere;
    }


    public int getOreDiGioco() {
        return OreDiGioco;
    }


}
