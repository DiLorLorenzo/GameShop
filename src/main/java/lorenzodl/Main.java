package lorenzodl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Collezione collezione = new Collezione();

        boolean continua = true;

        while (continua) {
            stampaMenu();
            int scelta = leggiIntero(scanner, "Scelta: ");

            try {
                switch (scelta) {
                    case 1 -> operazioneAggiungiVideogame(scanner, collezione);
                    case 2 -> operazioneAggiungiBoardgame(scanner, collezione);
                    case 3 -> operazioneCercaPerId(scanner, collezione);
                    case 4 -> operazioneRimuoviPerId(scanner, collezione);
                    case 5 -> operazioneAggiornaGiocoPerId(scanner, collezione);
                    case 6 -> operazioneAggiornaPrezzoTramiteId(scanner, collezione);
                    case 7 -> operazioneCercaPrezzoInferiore(scanner, collezione);
                    case 8 -> operazioneCercaBoardgamePerGiocatori(scanner, collezione);
                    case 9 -> collezione.stampaStatistiche();
                    case 0 -> {
                        continua = false;
                        System.out.println("Uscita dal programma.");
                    }
                    default -> System.out.println("Scelta non valida.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("ERRORE (dati non validi): " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("ERRORE (non trovato): " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("ERRORE (stato non valido): " + e.getMessage());
            }
        }

        scanner.close();
    }


    private static void stampaMenu() {
        System.out.println("\n=== MENU COLLEZIONE GIOCHI ===");
        System.out.println("1) Aggiungi Videogame");
        System.out.println("2) Aggiungi Boardgame");
        System.out.println("3) Cerca gioco per ID");
        System.out.println("4) Rimuovi gioco per ID");
        System.out.println("5) Aggiorna gioco (sostituzione completa, stesso ID)");
        System.out.println("6) Aggiorna prezzo gioco (dato ID)");
        System.out.println("7) Cerca giochi con prezzo inferiore a X");
        System.out.println("8) Cerca Boardgame per numero giocatori");
        System.out.println("9) Stampa statistiche collezione");
        System.out.println("0) Esci");
    }


    private static int leggiIntero(Scanner scanner, String messaggio) {
        while (true) {
            System.out.print(messaggio);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero intero valido.");
            }
        }
    }

    private static String leggiStringaNonVuota(Scanner scanner, String messaggio) {
        while (true) {
            System.out.print(messaggio);
            String input = scanner.nextLine();
            if (!input.isBlank()) {
                return input.trim();
            }
            System.out.println("Valore non valido. Riprova.");
        }
    }

    private static Videogame.Piattaforma leggiPiattaforma(Scanner scanner) {
        while (true) {
            System.out.print("Piattaforma (PC, PLAYSTATION5, XBOX): ");
            try {
                return Videogame.Piattaforma.valueOf(scanner.nextLine().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Piattaforma non valida.");
            }
        }
    }

    private static Videogame.Genere leggiGenere(Scanner scanner) {
        while (true) {
            System.out.print("Genere (SOULSLIKE, PUZZLE, ACTION, ADVENTURE, PLATFORM): ");
            try {
                return Videogame.Genere.valueOf(scanner.nextLine().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Genere non valido.");
            }
        }
    }


    private static void operazioneAggiungiVideogame(Scanner scanner, Collezione collezione) {
        String id = leggiStringaNonVuota(scanner, "ID: ");
        String titolo = leggiStringaNonVuota(scanner, "Titolo: ");
        int annoUscita = leggiIntero(scanner, "Anno uscita: ");

        int prezzo = leggiIntero(scanner, "Prezzo: ");
        if (prezzo <= 0) throw new IllegalArgumentException("Il prezzo deve essere maggiore di 0");

        Videogame.Piattaforma piattaforma = leggiPiattaforma(scanner);

        int oreDiGioco = leggiIntero(scanner, "Ore di gioco: ");
        if (oreDiGioco < 0) throw new IllegalArgumentException("Le ore di gioco non possono essere negative");

        Videogame.Genere genere = leggiGenere(scanner);

        Videogame videogame = new Videogame(
                id, titolo, annoUscita, prezzo,
                piattaforma, oreDiGioco, genere
        );

        collezione.aggiungiGioco(videogame);
        System.out.println("Videogame aggiunto correttamente.");
    }

    private static void operazioneAggiungiBoardgame(Scanner scanner, Collezione collezione) {
        String id = leggiStringaNonVuota(scanner, "ID: ");
        String titolo = leggiStringaNonVuota(scanner, "Titolo: ");
        int annoUscita = leggiIntero(scanner, "Anno uscita: ");

        int prezzo = leggiIntero(scanner, "Prezzo: ");
        if (prezzo <= 0) throw new IllegalArgumentException("Il prezzo deve essere maggiore di 0");

        int numGiocatori = leggiIntero(scanner, "Numero giocatori (2–10): ");
        int durataMedia = leggiIntero(scanner, "Durata media (minuti): ");

        Boardgame boardgame = new Boardgame(
                id, titolo, annoUscita, prezzo,
                numGiocatori, durataMedia
        );

        collezione.aggiungiGioco(boardgame);
        System.out.println("Boardgame aggiunto correttamente.");
    }

    private static void operazioneAggiornaPrezzoTramiteId(Scanner scanner, Collezione collezione) {
        String id = leggiStringaNonVuota(scanner, "ID del gioco: ");
        Game gioco = collezione.cercaGiocoPerId(id);

        int nuovoPrezzo = leggiIntero(scanner, "Nuovo prezzo: ");
        if (nuovoPrezzo <= 0) throw new IllegalArgumentException("Il prezzo deve essere maggiore di 0");

        gioco.setPrezzo(nuovoPrezzo);
        System.out.println("Prezzo aggiornato correttamente.");
    }

    private static void operazioneAggiornaGiocoPerId(Scanner scanner, Collezione collezione) {
        String idDaAggiornare = leggiStringaNonVuota(scanner, "ID del gioco da aggiornare: ");

        collezione.cercaGiocoPerId(idDaAggiornare); // verifica esistenza

        System.out.println("1) Videogame  2) Boardgame");
        int tipo = leggiIntero(scanner, "Tipo: ");

        Game giocoAggiornato;

        if (tipo == 1) {
            String titolo = leggiStringaNonVuota(scanner, "Titolo: ");
            int anno = leggiIntero(scanner, "Anno uscita: ");
            int prezzo = leggiIntero(scanner, "Prezzo: ");
            Videogame.Piattaforma piattaforma = leggiPiattaforma(scanner);
            int ore = leggiIntero(scanner, "Ore di gioco: ");
            Videogame.Genere genere = leggiGenere(scanner);

            giocoAggiornato = new Videogame(
                    idDaAggiornare, titolo, anno, prezzo,
                    piattaforma, ore, genere
            );
        } else {
            String titolo = leggiStringaNonVuota(scanner, "Titolo: ");
            int anno = leggiIntero(scanner, "Anno uscita: ");
            int prezzo = leggiIntero(scanner, "Prezzo: ");
            int num = leggiIntero(scanner, "Numero giocatori: ");
            int durata = leggiIntero(scanner, "Durata media: ");

            giocoAggiornato = new Boardgame(
                    idDaAggiornare, titolo, anno, prezzo,
                    num, durata
            );
        }

        collezione.aggiornaGiocoPerId(idDaAggiornare, giocoAggiornato);
        System.out.println("Gioco aggiornato correttamente.");
    }

    private static void operazioneCercaPerId(Scanner scanner, Collezione collezione) {
        String id = leggiStringaNonVuota(scanner, "ID da cercare: ");
        Game gioco = collezione.cercaGiocoPerId(id);
        System.out.println(gioco.getTitolo() + " - " + gioco.getPrezzo() + "€");
    }

    private static void operazioneRimuoviPerId(Scanner scanner, Collezione collezione) {
        String id = leggiStringaNonVuota(scanner, "ID da rimuovere: ");
        collezione.rimuoviGiocoPerId(id);
        System.out.println("Gioco rimosso correttamente.");
    }

    private static void operazioneCercaPrezzoInferiore(Scanner scanner, Collezione collezione) {
        int prezzoMassimo = leggiIntero(scanner, "Prezzo massimo: ");
        List<Game> risultati = collezione.cercaGiochiConPrezzoInferiore(prezzoMassimo);

        risultati.forEach(g ->
                System.out.println(g.getTitolo() + " - " + g.getPrezzo() + "€"));
    }

    private static void operazioneCercaBoardgamePerGiocatori(Scanner scanner, Collezione collezione) {
        int numeroGiocatori = leggiIntero(scanner, "Numero giocatori: ");
        List<Boardgame> risultati =
                collezione.cercaBoardgamePerNumeroGiocatori(numeroGiocatori);

        risultati.forEach(bg ->
                System.out.println(bg.getTitolo()
                        + " | min: " + bg.getGiocatoriMinimi()));
    }
}
