//Realizzare un programma Java per la gestione di una parrucchiera. Il progetto deve essere sviluppato in più step, aumentando gradualmente la difficoltà e aggiungendo nuove funzionalità.
//STEP 1 – Gestione di un singolo cliente
//Creare due array paralleli:
//Un array servizi contenente i nomi dei servizi offerti dalla parrucchiera (ad esempio: taglio, piega, colore, shampoo, permanente).
//Un array prezzi contenente i relativi prezzi.
//Il programma deve:Visualizzare il listino dei servizi disponibili con i relativi prezzi.Chiedere al cliente quanti servizi desidera effettuare.Per ogni servizio, chiedere il nome del servizio richiesto.Verificare se il servizio è presente nell'array servizi.Se il servizio è presente, individuare il prezzo corrispondente nell'array prezzi e aggiungerlo al totale.Se il servizio non è presente, visualizzare un messaggio di errore.Al termine, visualizzare il totale da pagare.
//STEP 2 – Introduzione delle Gift Card e degli sconti
//La parrucchiera decide di introdurre alcune promozioni per incentivare i clienti ad acquistare più servizi.
//Lo studente deve ideare e realizzare almeno 3 Gift Card, ciascuna con una propria promozione.
//Le Gift Card sono a cura dello studente: sarà quindi lo studente a decidere quali servizi abbinare e quale sconto applicare.
//Esempi di promozioni:
//Gift Card 1: se il cliente sceglie piega e colore, riceve uno sconto del 15%.
//Gift Card 2: 
//Nel mese del compleanno, il cliente riceve uno sconto del 20% su qualsiasi servizio
//Gift Card 3: se il cliente sceglie colore e trattamento, riceve uno sconto del 10%.
//Il programma deve:Verificare se i servizi acquistati dal cliente permettono di ottenere una delle Gift Card.Applicare lo sconto previsto dalla promozione.Visualizzare il totale iniziale, la promozione applicata, l'importo dello sconto e il totale finale da pagare.
//STEP 3 – Gestione di più clienti
//La parrucchiera vuole utilizzare il programma per gestire più clienti durante la giornata.
//Modificare il programma in modo che:Dopo aver concluso l'acquisto di un cliente, venga chiesto se si desidera inserire un altro cliente.Se la risposta è sì, il programma deve ripetere tutte le operazioni previste negli step precedenti.Se la risposta è no, il programma deve terminare la gestione dei clienti.
//Ogni cliente deve avere il proprio totale di spesa e i propri eventuali sconti, senza che questi vengano sommati a quelli dei clienti precedenti.
//STEP 4 – Calcolo del guadagno totale del negozio
//Al termine della giornata lavorativa, la parrucchiera vuole conoscere il guadagno complessivo del negozio.
//Modificare il programma in modo da:Calcolare il totale incassato da tutti i clienti.Considerare gli eventuali sconti applicati tramite le Gift Card.Sommare gli importi effettivamente pagati dai clienti.Visualizzare, al termine del programma, il numero totale di clienti serviti.Visualizzare il guadagno totale della parrucchiera a fine giornata 


import java.io.*;

public class parrucca {
    public static void main(String[] args) throws Exception {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        String[] servizi = {"taglio", "piega", "colore", "shampoo", "permanente", "trattamento"};
        double[] prezzi = {20, 25, 45, 10, 60, 30};
        int numeroServizi = 6;

        String[] nomiClienti = new String[100];
        boolean[] compleanniDichiarati = new boolean[100];
        int numeroNomi = 0;

        int clienti = 0;
        double guadagnoTotale = 0;
        String altroCliente = "si";

        int giornata = 1;
        String altraGiornata = "si";

        while (altraGiornata.equals("si")) {

            clienti = 0;
            altroCliente = "si";

            System.out.println("\n========== GIORNATA " + giornata + " ==========");

            while (altroCliente.equals("si") && clienti < 5) {
                double totale = 0;
                boolean[] scelti = new boolean[6];
                int quantiServizi;

                System.out.println("\nNome del cliente:");
                String nome = input.readLine();

                boolean abituale = false;
                boolean compleannoGiaDichiarato = false;
                int posizioneNome = 0;

                while (posizioneNome < numeroNomi) {
                    if (nome.equals(nomiClienti[posizioneNome])) {
                        abituale = true;

                        if (compleanniDichiarati[posizioneNome]) {
                            compleannoGiaDichiarato = true;
                        }
                    }
                    posizioneNome++;
                }

                if (compleannoGiaDichiarato) {
                    System.out.println("ATTENZIONE! ME VUOI TRUFFA'!");
                    System.out.println(nome + ": Ma oggi e' il mio compleanno!");
                    System.out.println("Parrucchiere: SE CIAO E IO SONO ANITA CHE NON CAPISCE NIENTE, HAI GIA' DETTO CHE IERI ERA IL TUO COMPLEANNO!");
                    System.out.println("Parrucchiere: Pronto Carabinieri? Venite subito!");

                    System.out.println("--- ARRIVANO I CARABINIERI ---");
                    System.out.println("Carabiniere: Buongiorno, cosa succede?");
                    System.out.println("Parrucchiere: Questo cliente festeggia il compleanno tutti i giorni!");
                    System.out.println("Carabiniere: Signore, ci puo' spiegare questa situazione?");
                    System.out.println(nome + ": Ehm... oggi compio di nuovo gli anni...");
                    System.out.println("Carabiniere: Non funziona cosi'!");
                    System.out.println("Carabiniere: Vieni in caserma con noi che ci divertiamo con i nostri giocattoli per adulti");
                    System.out.println("--- CLIENTE ALLONTANATO ---");

                    clienti++;
                } else {

                    if (abituale == false) {
                        nomiClienti[numeroNomi] = nome;
                        compleanniDichiarati[numeroNomi] = false;
                        numeroNomi++;
                    }

                    System.out.println("Listino servizi:");
                    int i = 0;

                    while (i < numeroServizi) {
                        System.out.println(servizi[i] + " - " + prezzi[i] + " euro");
                        i++;
                    }

                    System.out.println("Quanti servizi desideri?");
                    quantiServizi = Integer.parseInt(input.readLine());

                    while (quantiServizi < 1) {
                        System.out.println("Inserisci almeno 1 servizio:");
                        quantiServizi = Integer.parseInt(input.readLine());
                    }

                    i = 0;

                    while (i < quantiServizi) {
                        System.out.println("Scrivi il nome del servizio:");
                        String richiesto = input.readLine();

                        int posizione = 0;
                        boolean trovato = false;

                        while (posizione < numeroServizi && trovato == false) {
                            if (richiesto.equals(servizi[posizione])) {
                                totale = totale + prezzi[posizione];
                                scelti[posizione] = true;
                                trovato = true;
                            } else {
                                posizione++;
                            }
                        }

                        if (trovato == false) {
                            System.out.println("Servizio non disponibile.");
                        }

                        i++;
                    }

                    System.out.println("Sei nel mese del tuo compleanno? (si/no)");
                    String compleanno = input.readLine();

                    String promozione = "Nessuna promozione";
                    double sconto = 0;

                    if (abituale) {
                        promozione = "Cliente abituale: 30%";
                        sconto = totale * 0.30;
                    }

                    if (compleanno.equals("si") && totale > 0) {
                        posizioneNome = 0;

                        while (posizioneNome < numeroNomi) {
                            if (nome.equals(nomiClienti[posizioneNome])) {
                                compleanniDichiarati[posizioneNome] = true;
                            }
                            posizioneNome++;
                        }

                        promozione = "Compleanno 20% + cliente abituale 30%";
                        sconto = sconto + totale * 0.20;

                    } else if (scelti[1] && scelti[2] && !abituale) {
                        promozione = "Gift Card piega e colore: 15%";
                        sconto = totale * 0.15;

                    } else if (scelti[2] && scelti[5] && !abituale) {
                        promozione = "Gift Card colore e trattamento: 10%";
                        sconto = totale * 0.10;
                    }

                    double totaleFinale = totale - sconto;

                    System.out.println("Totale iniziale: " + totale + " euro");
                    System.out.println("Promozione: " + promozione);
                    System.out.println("Sconto: " + sconto + " euro");
                    System.out.println("Totale da pagare: " + totaleFinale + " euro");

                    guadagnoTotale = guadagnoTotale + totaleFinale;
                }

                clienti++;

                if (clienti < 5) {
                    System.out.println("Vuoi inserire un altro cliente? (si/no)");
                    altroCliente = input.readLine();
                }
            }

            System.out.println("\n--- FINE GIORNATA " + giornata + " ---");
            System.out.println("Clienti serviti: " + clienti);
            System.out.println("Guadagno totale: " + guadagnoTotale + " euro");

            System.out.println("\nVuoi iniziare una nuova giornata? (si/no)");
            altraGiornata = input.readLine();

            giornata++;
        }

        System.out.println("\n========== FINE ATTIVITA' ==========");
        System.out.println("Giornate lavorate: " + (giornata - 1));
        System.out.println("Guadagno totale complessivo: " + guadagnoTotale + " euro");
    }
}
