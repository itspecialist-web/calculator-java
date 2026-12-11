# Metrika, pregled i statička analiza - `calculator-java`

## 1. Metrika (LOC)

| Fajl | Ukupno linija (LOC) | Efektivne linije koda (SLOC – bez praznih linija i komentara) |
| :--- | :---: | :---: |
| `Start.java` | 26 | 19 |
| `Calculator.java` | 188 | 129 |
| **Ukupno za projekat** | **214** | **148** |


## 2. Izveštaj o pregledu koda i statičkoj analizi

- `Start.java` – 6 – Naziv promenljive `Expression` počinje velikim slovom, što krši Java konvenciju imenovanja promenljivih (`camelCase`: `expression`).
- `Start.java` – 12 – `Scanner` se kreira iznova u svakoj iteraciji `while` petlje umesto jednom pre petlje; ako petlja ne završi unosom `"exit"`, resurs ostaje otvoren (resource leak).
- `Start.java` – 15 – Poređenje `Expression.equals("exit")` nije zaštićeno od `null` vrednosti i osetljivo je na razmake ili velika slova (bezbednije je `"exit".equalsIgnoreCase(...)`).
- `Start.java` – 16-17 – Zatvaranje `scanIn.close()` zatvara i `System.in` tok; promenljiva `active` je suvišna jer se iz petlje može izaći direktno pomoću `break`.
- `Calculator.java` – 6 – Polje `finalResult` je `static` i deli se na nivou cele klase umesto da metoda `Calculate` vraća rezultat direktno. To narušava bezbednost u višenitnom radu (thread-safety) i ostavlja staro stanje između poziva.
- `Calculator.java` – 18 – Naziv metode `ToString()` počinje velikim slovom (krši `camelCase` konvenciju) i previše je sličan standardnoj `Object.toString()` metodi.
- `Calculator.java` – 19 – U metodi `ToString()` znak `-` se koristi unutar regex klase znakova `[...]` u `split(...)`; iako je na kraju stringa, dobra praksa je eksplicitno ga izdvojiti/escapovati da ne bi došlo do greške ako se redosled promeni.
- `Calculator.java` – 24 – Naziv metode `Run(String expression)` počinje velikim slovom umesto `camelCase` (`run`) i predstavlja suvišan omotač koji samo poziva `evaluateExpression`.
- `Calculator.java` – 32 – Nedostaje provera da li je `expression` jednak `null` ili prazan string (`""`) pre poziva `expression.charAt(0)`, što izaziva `NullPointerException` ili `StringIndexOutOfBoundsException`.
- `Calculator.java` – 34 – Izraz `0 + expression` oslanja se na implicitno spajanje broja i stringa umesto eksplicitnog `"0" + expression`.
- `Calculator.java` – 37 – `expression.split(...)` ne obrađuje razmake u izrazu (npr. `"2 + 3"`) niti negativne brojeve posle drugog operatora (npr. `"5*-2"` proizvodi prazan element u nizu `numbers` i vraća `"ERROR"`).
- `Calculator.java` – 41 – Petlja ide do `expression.length() - 1` umesto `expression.length()`, pa se poslednji karakter izraza ignoriše (npr. neispravan izraz `"5+3+"` prolazi bez greške za završni `+`).
- `Calculator.java` – 63 – Hvatanje opšteg `Exception exc` umesto konkretnog `NumberFormatException` predstavlja preširoko hvatanje izuzetaka (Code Smell).
- `Calculator.java` – 74 – Naziv metode `Calculate` počinje velikim slovom umesto `camelCase` (`calculate`); takođe koristi rekurziju umesto petlje, što kod dugačkih izraza može izazvati `StackOverflowError`.
- `Calculator.java` – 76 – Ako lista `numbers` ima 0 elemenata, uslov `numbers.size() == 1` nikada nije ispunjen, pa metoda završava bez ažuriranja `finalResult` i vraća prethodno sačuvanu vrednost.
- `Calculator.java` – 86-184 – Veliko dupliranje koda (Code Smell – Duplicate Code): identična logika za računanje i ažuriranje listi ponavlja se osam puta za `*`, `/`, `+` i `-`. Promenljiva `result` je takođe suvišna jer se inicijalizuje na `0` i odmah sabira (`result += ...`).
- `Calculator.java` – 98, 123 – Nedostaje provera deljenja nulom pre operacije `/`; kod `float` tipa to tiho daje `Infinity` ili `NaN` umesto jasne greške.
