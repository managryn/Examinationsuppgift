import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private ArrayList<Contact> kontakter = new ArrayList<>();

    void main() {
        Scanner scanner = new Scanner(System.in);
        boolean programmetKors = true;

        while (programmetKors) {
            visaMeny();
            String val = scanner.nextLine().trim();

            switch (val) {
                case "1" -> laggTillKontakt(scanner);
                case "2" -> visaAllaKontakter();
                case "0" -> programmetKors = false;
                default -> IO.println("Okänt menyval. Välj 1, 2 eller 0.");
            }
        }

        IO.println("Programmet avslutas.");
        scanner.close();
    }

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

        while (namn.isBlank()) {
            IO.println("Namnet får inte vara tomt.");
            IO.print("Ange namn igen: ");
            namn = scanner.nextLine().trim();
        }

        IO.print("Ange e-postadress: ");
        String epost = scanner.nextLine().trim();

        IO.print("Ange telefonnummer: ");
        String telefonnummer = scanner.nextLine().trim();

        Contact kontakt = new Contact(namn, epost, telefonnummer);
        kontakter.add(kontakt);

        IO.println("Kontakten har lagts till.");
    }

    void visaAllaKontakter() {
        if (kontakter.isEmpty()) {
            IO.println("Det finns inga sparade kontakter.");
            return;
        }

        IO.println("=== Alla kontakter ===");

        for (Contact kontakt : kontakter) {
            IO.println("Namn: " + kontakt.getNamn());
            IO.println("E-post: " + kontakt.getEpost());
            IO.println("Telefonnummer: " + kontakt.getTelefonnummer());
            IO.println("--------------------");
        }
    }
}