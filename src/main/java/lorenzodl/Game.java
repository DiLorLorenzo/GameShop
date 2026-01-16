package lorenzodl;

 abstract  class Game {
     private final String id;
     private final String titolo;
     private final int annoUscita;
     private int prezzo;

     protected Game(String id, String titolo, int annoUscita, int prezzo) {
         this.id = id;
         this.titolo = titolo;
         this.annoUscita = annoUscita;
         this.prezzo = prezzo;
     }

     public String getId() {
         return id;
     }

     public String getTitolo() {
         return titolo;
     }

     public int getAnnoUscita() {
         return annoUscita;
     }

     public int getPrezzo() {
         return prezzo;
     }

     public void setPrezzo(int prezzo) {
         if (prezzo <= 0) {
             throw new IllegalArgumentException(
                     "Il prezzo deve essere maggiore di 0"
             );
         }
         this.prezzo = prezzo;
     }
 }