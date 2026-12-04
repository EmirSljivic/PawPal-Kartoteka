# PawPal-Kartoteka
JAVA Projekat PawPal Kartoteka - Sklonište za pse.

** O Projektu **

PawPal Kartoteka je aplikacija koja omogućava upravljanje kartonima pasa koji se nalaze unutar sistema.

** Korištene tehnologije **

Java – programski jezik korišten za razvoj aplikacije.

Java Swing – izrada grafičkog korisničkog interfejsa (GUI).

MongoDB – baza podataka za pohranu podataka o psima.

MongoDB Java Driver 4.11.0 – povezivanje Java aplikacije s MongoDB bazom podataka.

IntelliJ IDEA – razvojno okruženje.

Git i GitHub – praćenje verzija i pohrana izvornog koda.

** Funkcionalnosti aplikacije **

Prikaz pasa - prikaz svih evidentiranih pasa u tabeli.

Dodavanje pasa - mogućnost dodavanja novih pasa u sistem (Ime, Dob, Pasmina, Status, Veličina).

Ažuriranje kartona - mogućnost izmjene informacija unutar označenog kartona.

Brisanje kartona - mogućnost brisanja označenog kartona iz sistema.

Udomljavanje pasa - mogućnost udomljavanja pasa koji se nalaze u sistemu.

Export podataka - mogućnost exporta podataka u CSV datoteci.

Dnevnik aktivnosti - automatsko evidentiranje bilo kakve promjene u sistemu (dodavnanje psa, brisanje kartona, ažuriranje, udomljavanje).

** Struktura projekta **

Projekat je organizovan kroz sljedeće klase:

Main - Pokretanje aplikacije i kreiranje glavnog prozora.

MongoDBConnection - Uspostavljanje konekcije s MongoDB bazom podataka.

Pas - Model klase koji predstavlja jednog psa i njegove atribute.

PasDAO - Komunikacija s MongoDB bazon podataka i CRUD operacije.

PocetniPodaci - Provjera kolekcije i unos početnih podataka ako je prazna.

PawPalForm - Grafički interfejs i upravljanje korisničkim akcijama.

ExportService - Export podataka i generisanje statistike u CSV datoteci.

LogService - Evidentiranje aktivnosti u tekstaulnu datoteku.

** Pokretanje aplikacije **

Za pokretanje aplikacije potrebno je:

1.Instalirati Java Development Kit (JDK).

2.Instalirati i pokrenuti MongoDB server.

3.Otvoriti projekat u IntelliJ IDEA.

4.Osigurati da je MongoDB Java Driver 4.11.0 dostupan projektu.

5.Provjeriti konfiguraciju konekcije u klasi MongoDBConnection.

6.Pokrenuti klasu Main.

** Početni podaci **

Aplikacija automatski unosi sljedeće podatke prilikom prvog pokretanja:

Ime: Rex, Luna, Boris, Zara

Dob: 3, 2, 7, 1

Pasmina: Mješanac, Labrador, Mješanac, Husky

Status: U skloništu, U skloništu, Na liječenju, U skloništu

Veličina: Veliki, Srednji, Mali, Srednji

** Čuvanje podataka **

Podaci o psima čuvaju se u MongoDB bazi podataka,  u kolekciji Psi.

Dnevnik aktivnosti pohranjuje se u tekstualnoj datoteci aktivnosti.log.

Evidencija pasa se može exportovati kao CSV datoteka.

** Namjena ** 

Projekat je izrađen u sklopu nastavnog predmeta 'Programiranje u JAVI'.
