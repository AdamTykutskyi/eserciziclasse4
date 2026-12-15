//ESERCIZIO JAVA – Gestione di un negozio di abbigliamento
//Il progetto consiste nella realizzazione di un programma Java per gestire le vendite di un negozio di
//abbigliamento. Il programma dovrà essere sviluppato in più step, aumentando gradualmente la difficoltà
//STEP 1 – Gestione di un singolo cliente
//Creare due array paralleli:
// Un array prodotti contenente i nomi dei prodotti venduti (maglietta, pantaloni, felpa,
//giacca,scarpe).
// Un array prezzi contenente i relativi prezzi.
//Il programma deve:
//1. Visualizzare il listino dei prodotti disponibili con i relativi prezzi.
//2. Chiedere al cliente quanti prodotti desidera acquistare.
//3. Per ogni prodotto, chiedere il nome del prodotto desiderato.
//4. Verificare se il prodotto è presente nell&#39;array prodotti.
//5. Se il prodotto è presente, individuare il prezzo corrispondente nell&#39;array prezzi.
//6. Visualizzare il nome del prodotto e il suo prezzo, chiedendo al cliente se desidera acquistarlo.
//7. Se il cliente risponde SÌ, il prezzo del prodotto viene aggiunto al totale.
//8. Se il cliente risponde NO, il prodotto non viene acquistato e il suo prezzo non viene aggiunto al
//totale.
//9. Se il prodotto non è presente nell&#39;array, visualizzare un messaggio di errore.
//10. Al termine, visualizzare il totale effettivo da pagare.
//STEP 2 – Gestione di più clienti
//Il negozio vuole utilizzare il programma per gestire più clienti durante la giornata.
//Modificare il programma in modo che:
//1. Dopo aver concluso gli acquisti di un cliente, venga chiesto se si desidera inserire un altro cliente.
//2. Se la risposta è SI, il programma deve ripetere tutte le operazioni dello STEP 1.
//3. Se la risposta è NO, il programma deve terminare la gestione dei clienti.
//4. Ogni cliente deve avere il proprio carrello e il proprio totale di spesa.
//5. Il carrello deve essere svuotato prima di iniziare gli acquisti del cliente successivo.
//STEP 3 – Introduzione delle Gift Card e gestione dei clienti abituali
//Il negozio decide di introdurre alcune promozioni per fidelizzare i clienti e incentivare gli acquisti.
// Gift Card 1: se il cliente acquista una maglietta e un pantalone, riceve uno sconto del 10%.
// Gift Card 2: se il cliente acquista almeno 3 prodotti, riceve uno sconto del 15%.
// Gift Card 3: se il cliente acquista una giacca e un paio di scarpe, riceve uno sconto del 20%.
//Il programma deve:
//1. Verificare se i prodotti presenti nel carrello permettono di ottenere una Gift Card.
//2. Applicare lo sconto previsto.
//3. Visualizzare il totale iniziale, la promozione applicata, l&#39;importo dello sconto e il totale finale
//STEP 4 – Gift Card 4: Diventare cliente abituale
//Il negozio decide di premiare i clienti più fedeli.
//Gift Card 4: un cliente diventa cliente abituale se effettua almeno 3 acquisti nel negozio.
//Quando un cliente raggiunge questo requisito:
// Viene riconosciuto come cliente abituale.
// Riceve uno sconto permanente del 10% sugli acquisti successivi.
// Il programma deve comunicargli che è diventato cliente abituale.
//STEP 5– Creazione del vettore dei clienti abituali
//Creare un nuovo vettore chiamato clientiAbituali, che deve contenere esclusivamente i nomi dei clienti
//che hanno raggiunto il requisito per diventare clienti abituali)
import java.io.*;
import java.util.Arrays;

public class abbigliamento {
    public static void main(String[] args) throws Exception {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        String[] prodotti = {"maglietta", "pantaloni", "felpa", "giacca", "scarpe"};
        double[] prezzi = {20.0, 40.0, 35.0, 80.0, 50.0};

        String[] nomiClienti = new String[0];
        int[] acquistiClienti = new int[0];
        String[] clientiAbituali = new String[0];
        int numeroClientiAbituali = 0;
        boolean continua = true;

        while (continua) {
            System.out.println("Nome del cliente:");
            String nomeCliente = input.readLine().trim();

            int posizioneCliente = 0;
            while (posizioneCliente < nomiClienti.length
                    && !nomiClienti[posizioneCliente].equalsIgnoreCase(nomeCliente)) {
                posizioneCliente++;
            }

            if (posizioneCliente == nomiClienti.length) {
                nomiClienti = Arrays.copyOf(nomiClienti, nomiClienti.length + 1);
                acquistiClienti = Arrays.copyOf(acquistiClienti, acquistiClienti.length + 1);
                nomiClienti[posizioneCliente] = nomeCliente;
            }

            boolean clienteAbituale = false;
            int posizioneAbituale = 0;
            while (posizioneAbituale < numeroClientiAbituali
                    && !clientiAbituali[posizioneAbituale].equalsIgnoreCase(nomeCliente)) {
                posizioneAbituale++;
            }
            if (posizioneAbituale < numeroClientiAbituali) {
                clienteAbituale = true;
                System.out.println("Sei un cliente abituale: ricevi uno sconto permanente del 10%.");
            }

            System.out.println("Listino prodotti:");
            int i = 0;
            while (i < prodotti.length) {
                System.out.println(prodotti[i] + " - " + prezzi[i] + " euro");
                i++;
            }

            int quantita;
            do {
                System.out.println("Quanti prodotti desideri acquistare?");
                quantita = Integer.parseInt(input.readLine());
                if (quantita < 1) {
                    System.out.println("Inserisci un numero maggiore di zero.");
                }
            } while (quantita < 1);

            double totaleIniziale = 0;
            int prodottiAcquistati = 0;
            boolean[] prodottiNelCarrello = new boolean[prodotti.length];
            i = 0;

            while (i < quantita) {
                System.out.println("Nome del prodotto desiderato:");
                String richiesto = input.readLine().trim();

                int posizione = 0;
                boolean trovato = false;
                while (posizione < prodotti.length && !trovato) {
                    if (richiesto.equalsIgnoreCase(prodotti[posizione])) {
                        trovato = true;
                    } else {
                        posizione++;
                    }
                }

                if (trovato) {
                    System.out.println(prodotti[posizione] + " costa " + prezzi[posizione] + " euro.");
                    System.out.println("Vuoi acquistarlo?");
                    String risposta = input.readLine().trim();

                    if (risposta.equalsIgnoreCase("si") || risposta.equalsIgnoreCase("sì")) {
                        totaleIniziale=totaleIniziale+prezzi[posizione];
                        prodottiAcquistati++;
                        prodottiNelCarrello[posizione] = true;
                    } else {
                        System.out.println("Prodotto non acquistato.");
                    }
                } else {
                    System.out.println("Errore: prodotto non presente nel listino.");
                }

                i++;
            }

            String promozione = "Nessuna Gift Card";
            int percentualePromozione = 0;

            if (prodottiNelCarrello[0] && prodottiNelCarrello[1]) {
                promozione = "Gift Card 1";
                percentualePromozione = 10;
            }
            if (prodottiAcquistati >= 3 && percentualePromozione < 15) {
                promozione = "Gift Card 2";
                percentualePromozione = 15;
            }
            if (prodottiNelCarrello[3] && prodottiNelCarrello[4] && percentualePromozione < 20) {
                promozione = "Gift Card 3";
                percentualePromozione = 20;
            }

            double scontoPromozione=totaleIniziale*percentualePromozione/100;
            double totaleDopoPromozione=totaleIniziale-scontoPromozione;
            double scontoFedelta = 0;
            if (clienteAbituale) {
                scontoFedelta=totaleDopoPromozione*10/100;
            }
            double totaleFinale=totaleDopoPromozione-scontoFedelta;

            System.out.println("Totale iniziale: " + totaleIniziale + " euro");
            System.out.println("Promozione applicata: " + promozione);
            System.out.println("Sconto promozionale: " + scontoPromozione + " euro");
            System.out.println("Sconto cliente abituale: " + scontoFedelta + " euro");
            System.out.println("Totale effettivo da pagare: " + totaleFinale + " euro");

            if (prodottiAcquistati > 0) {
                acquistiClienti[posizioneCliente]++;

                if (acquistiClienti[posizioneCliente] == 3) {
                    clientiAbituali = Arrays.copyOf(clientiAbituali, numeroClientiAbituali + 1);
                    clientiAbituali[numeroClientiAbituali] = nomeCliente;
                    numeroClientiAbituali++;
                    System.out.println("Hai effettuato 3 acquisti e sei diventato cliente abituale!");
                }
            }

            System.out.println("Vuoi inserire un altro cliente?");
            String rispostaCliente = input.readLine().trim();
            continua = rispostaCliente.equalsIgnoreCase("si") || rispostaCliente.equalsIgnoreCase("sì");
        }

        System.out.println("Clienti abituali:");
        int i = 0;
        while (i < numeroClientiAbituali) {
            System.out.println(clientiAbituali[i]);
            i++;
        }
    }
}

