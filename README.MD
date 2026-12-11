# Kontaktbok

En enkel kontaktbok utvecklad i Java som körs i terminalen. Tyvärr bara G nivå men har grottat ner mig i både googles Gson och lite i Jacksson.

## Funktioner

- Lägga till kontakter.
- Visa alla sparade kontakter.
- Hantera tomma namn och tom kontaktlista.
- Hantera felaktiga menyval.
- Avsluta programmet.
- Telefonnummer klarar av landskoder pga användning av string.
- Github-vänlig README.md

## Projektstruktur

- `Main.java` – meny, programlogik och hantering av kontakter.
- `Contact.java` – klass för kontaktobjekt.

Kontakterna lagras i en ArrayList under tiden programmet körs.

## Testning

Programmet testas manuellt med olika menyval och både giltig och felaktig inmatning.

## Begränsningar

- Kontakterna sparas inte i JSON eller CSV utan försvinner när programmet avslutas.
- Ingen validering på mejl