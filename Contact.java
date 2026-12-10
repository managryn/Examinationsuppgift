public class Contact {
    private String namn;
    private String epost;
    private String telefonnummer;

    public Contact(String namn, String epost, String telefonnummer) {
        this.namn = namn;
        this.epost = epost;
        this.telefonnummer = telefonnummer;
    }

    public String getNamn() {
        return namn;
    }

    public String getEpost() {
        return epost;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }
}