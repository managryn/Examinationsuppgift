// Ett Contact-objekt håller ihop uppgifterna för en person.
public class Contact {
    // fälten är privata, så andra klasser läser dom med metoderna nedan
    private String namn;
    private String epost;
    private String telefonnummer;

    // Konstruktorn körs när en ny kontakt skapas. this.namn är fältet som hör
    // till kontakten, medan namn är värdet som skickades in till konstruktorn.
    public Contact(String namn, String epost, String telefonnummer) {
        this.namn = namn;
        this.epost = epost;
        this.telefonnummer = telefonnummer;
    }

    // hämtar kontaktens namn
    public String getNamn() {
        return namn;
    }

    // Lämnar tillbaka den sparade epostadressen.
    public String getEpost() {
        return epost;
    }

    // hämtar telefonnummret som text
    public String getTelefonnummer() {
        return telefonnummer;
    }
}