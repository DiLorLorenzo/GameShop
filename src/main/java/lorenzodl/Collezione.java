package lorenzodl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class Collezione {

    private final List<Game> listaGiochi = new ArrayList<>();


    public void aggiungiGioco(Game giocoDaAggiungere) {
        if (giocoDaAggiungere == null) {
            throw new IllegalArgumentException("Il gioco non può essere null");
        }

        boolean idGiaPresente = listaGiochi.stream()
                .anyMatch(giocoPresente ->
                        giocoPresente.getId().equalsIgnoreCase(giocoDaAggiungere.getId()));

        if (idGiaPresente) {
            throw new IllegalArgumentException(
                    "Esiste già un gioco con ID: " + giocoDaAggiungere.getId()
            );
        }

        listaGiochi.add(giocoDaAggiungere);
    }


    public Game cercaGiocoPerId(String idDaCercare) {
        if (idDaCercare == null || idDaCercare.isBlank()) {
            throw new IllegalArgumentException("ID non valido");
        }

        return listaGiochi.stream()
                .filter(gioco -> gioco.getId().equalsIgnoreCase(idDaCercare))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Nessun gioco trovato con ID: " + idDaCercare
                        ));
    }


    public List<Game> cercaGiochiConPrezzoInferiore(int prezzoMassimo) {
        if (prezzoMassimo <= 0) {
            throw new IllegalArgumentException("Il prezzo massimo deve essere maggiore di 0");
        }

        return listaGiochi.stream()
                .filter(gioco -> gioco.getPrezzo() < prezzoMassimo)
                .collect(Collectors.toList());
    }


    public List<Boardgame> cercaBoardgamePerNumeroGiocatori(int numeroGiocatoriRichiesto) {
        if (numeroGiocatoriRichiesto < 1) {
            throw new IllegalArgumentException("Numero di giocatori non valido");
        }

        return listaGiochi.stream()
                .filter(gioco -> gioco.getClass() == Boardgame.class)
                .map(gioco -> (Boardgame) gioco)
                .filter(boardgame ->
                        numeroGiocatoriRichiesto >= boardgame.getGiocatoriMinimi())
                .collect(Collectors.toList());
    }


    public void rimuoviGiocoPerId(String idDaRimuovere) {
        if (idDaRimuovere == null || idDaRimuovere.isBlank()) {
            throw new IllegalArgumentException("ID non valido");
        }

        boolean giocoRimosso = listaGiochi.removeIf(
                gioco -> gioco.getId().equalsIgnoreCase(idDaRimuovere)
        );

        if (!giocoRimosso) {
            throw new NoSuchElementException(
                    "Nessun gioco trovato con ID: " + idDaRimuovere
            );
        }
    }


    public void aggiornaGiocoPerId(String idDaAggiornare, Game giocoAggiornato) {
        if (idDaAggiornare == null || idDaAggiornare.isBlank()) {
            throw new IllegalArgumentException("ID non valido");
        }

        if (giocoAggiornato == null) {
            throw new IllegalArgumentException("Il gioco aggiornato non può essere null");
        }

        if (!giocoAggiornato.getId().equalsIgnoreCase(idDaAggiornare)) {
            throw new IllegalArgumentException(
                    "L'ID del gioco aggiornato deve coincidere con l'ID da aggiornare"
            );
        }

        for (int i = 0; i < listaGiochi.size(); i++) {
            if (listaGiochi.get(i).getId().equalsIgnoreCase(idDaAggiornare)) {
                listaGiochi.set(i, giocoAggiornato);
                return;
            }
        }

        throw new NoSuchElementException(
                "Nessun gioco trovato con ID: " + idDaAggiornare
        );
    }



    public long contaVideogiochi() {
        return listaGiochi.stream()
                .filter(gioco -> gioco.getClass() == Videogame.class)
                .count();
    }

    public long contaBoardgame() {
        return listaGiochi.stream()
                .filter(gioco -> gioco.getClass() == Boardgame.class)
                .count();
    }

    public Game trovaGiocoConPrezzoMassimo() {
        return listaGiochi.stream()
                .max((gioco1, gioco2) ->
                        Integer.compare(gioco1.getPrezzo(), gioco2.getPrezzo()))
                .orElseThrow(() ->
                        new IllegalStateException("La collezione è vuota"));
    }

    public double calcolaPrezzoMedio() {
        if (listaGiochi.isEmpty()) {
            throw new IllegalStateException("La collezione è vuota");
        }

        return listaGiochi.stream()
                .mapToInt(Game::getPrezzo)
                .average()
                .orElse(0.0);
    }

    public void stampaStatistiche() {
        System.out.println("STATISTICHE COLLEZIONE");
        System.out.println("Totale videogiochi: " + contaVideogiochi());
        System.out.println("Totale giochi da tavolo: " + contaBoardgame());
        System.out.println("Prezzo medio: " + calcolaPrezzoMedio());

        Game giocoPiuCaro = trovaGiocoConPrezzoMassimo();
        System.out.println("Gioco più caro: "
                + giocoPiuCaro.getTitolo()
                + " (" + giocoPiuCaro.getPrezzo() + "€)");
    }
}
