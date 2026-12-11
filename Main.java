import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    private ArrayList<Contact> kontakter = new ArrayList<>();

    void main() {
        // Samma scanner används för både menyval och kontaktuppgifter.
        Scanner scanner = new Scanner(System.in);
        boolean programmetKors = true;

        // Menyn visas igen efter varje val. nextLine läser hela raden och trim tar bort
        // mellanslag i början och slutet så att t.ex. " 1 " också funkar.
        while (programmetKors) {
            visaMeny();
            String val = scanner.nextLine().trim();

            // här bestämms vad som ska hända, valet 0 gör att loopen tar slut
            switch (val) {
                case "1" -> laggTillKontakt(scanner);
                case "2" -> visaAllaKontakter();
                case "0" -> programmetKors = false;
                default -> IO.println("Okänt menyval. Välj 1, 2 eller 0.");
            }
        }

        // När loopen är klar skriver vi ett avslutsmeddelande och stänger scannern.
        IO.println("Programmet avslutas.");
        scanner.close();
    }

    // print på sista raden gör att man skriver sitt val direkt efter frågan
    void visaMeny() {
        IO.println("");
        IO.println("=== Kontaktbok ===");
        IO.println("1. Lägg till kontakt");
        IO.println("2. Visa alla kontakter");
        IO.println("0. Avsluta");
        IO.print("Ditt val: ");
    }

    void laggTillKontakt(Scanner scanner) {
        IO.print("Ange namn: ");
        String namn = scanner.nextLine().trim();
    //förhindra tomt namn
        while (namn.isBlank()) {
            IO.println("Namnet får inte vara tomt.");
            IO.print("Ange namn igen: ");
            namn = scanner.nextLine().trim();
        }

        // Om namnet är tomt eller bara innehåller blanktecken får användaren
        // försöka igen. Loopen fortsätter tills det finns ett namn att spara.
        while (namn.isBlank()) {
            IO.println("Namnet får inte vara tomt.");
            IO.print("Ange namn igen: ");
            namn = scanner.nextLine().trim();
        }

        // läser in epost och telefon som text så att t.ex. landskoder kan användas +46, string behövs för +
        IO.print("Ange e-postadress: ");
        String epost = scanner.nextLine().trim();

        IO.print("Ange telefonnummer: ");
        String telefonnummer = scanner.nextLine().trim();

        // Samlar uppgifterna i ett kontaktobjekt och lägger det sist i listan.
        Contact kontakt = new Contact(namn, epost, telefonnummer);
        kontakter.add(kontakt);

        IO.println("Kontakten har lagts till.");
    }

    void visaAllaKontakter() {
        // om listan är tom avslutar return metoden direkt efter meddelandet
        if (kontakter.isEmpty()) {
            IO.println("Det finns inga sparade kontakter.");
            return;
        }

        IO.println("=== Alla kontakter ===");

        // går igenom en kontakt i taget och hämtar uppgifterna med get-metoderna
        // strecken är endast för det visuella
        for (Contact kontakt : kontakter) {
            IO.println("Namn: " + kontakt.getNamn());
            IO.println("E-post: " + kontakt.getEpost());
            IO.println("Telefonnummer: " + kontakt.getTelefonnummer());
            IO.println("--------------------");
        }
    }
}