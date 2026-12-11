# Izveštaj o testiranju - `calculator-java`

## 1. Sistemsko testiranje (Black-box testiranje)

Testiranje je obavljeno metodom crne kutije (unosom različitih validnih, graničnih i neispravnih izraza bez menjanja izvornog koda).

| # | Ulazni izraz | Očekivani rezultat | Dobijeni rezultat | Status | Napomena |
| :-: | :--- | :--- | :--- | :---: | :--- |
| 1 | `4+5` | `9.0` | `9.0` | Prošao | Osnovno sabiranje |
| 2 | `10+5*4+3` | `33.0` | `33.0` | Prošao | Prioritet operacija (`*` pre `+`) |
| 3 | `-5+10` | `5.0` | `5.0` | Prošao | Negativan prvi operand |
| 4 | `10-3-2` | `5.0` | `5.0` | Prošao | Asocijativnost oduzimanja sleva nadesno |
| 5 | `10/2*3` | `15.0` | `15.0` | Prošao | Asocijativnost deljenja i množenja sleva nadesno |
| 6 | `4 + 5` | `9.0` | `9.0` | Prošao | Razmaci oko operanada |
| 7 | `""` (prazan unos) | Poruka o grešci (`ERROR`) | `StringIndexOutOfBoundsException` | **Pao** | Program se ruši na praznom stringu |
| 8 | `10/0` | Poruka o grešci (deljenje nulom) | `Infinity` | **Pao** | Nema obrade deljenja nulom |
| 9 | `0/0` | Poruka o grešci | `NaN` | **Pao** | Neobrađen nedefinisan rezultat |
| 10 | `5+3+` | Poruka o grešci (`ERROR`) | `8.0` | **Pao** | Završni operator se tiho ignoriše |
| 11 | `5+` | Poruka o grešci (`ERROR`) | `5.0` | **Pao** | Završni operator bez drugog operanda vraća prvi broj |
| 12 | `5*-2` | `-10.0` | `ERROR` | **Pao** | Negativan drugi operand nije podržan |
| 13 | `5+-2` | `3.0` | `ERROR` | **Pao** | Unarni minus posle operatora nije podržan |
| 14 | `(2+3)*4` | `20.0` | `ERROR` | **Pao** | Zagrade nisu podržane |
| 15 | `1.1+2.2` | `3.3` | `3.3000002` | **Pao** | Gubitak preciznosti zbog tipa `float` |
| 16 | `2,5+3,5` | `6.0` ili jasna poruka | `ERROR` | **Pao** | Decimalni zarez nije podržan |
| 17 | `abc` | Jasna poruka o grešci | `ERROR` | Delimično | Vraća generičku poruku bez detalja |
| 18 | `EXIT` / `exit ` | Izlaz iz programa | `ERROR` | **Pao** | Izlaz radi samo za tačno `"exit"` malim slovima |

---

## 2. Detektovani propusti i nedostaci

1. **Pad programa na praznom unosu (`""`)**: Ako korisnik pritisne Enter bez unosa izraza, program baca `StringIndexOutOfBoundsException` i puca umesto da ispiše grešku i nastavi sa radom.
2. **Ignorisanje završnog operatora (`5+3+`, `5+`)**: Program ne prepoznaje da izraz nije potpun, već ignoriše poslednji karakter i vraća rezultat prethodnog dela izraza.
3. **Nema kontrole deljenja nulom (`10/0`, `0/0`)**: Umesto upozorenja ili greške, vraća `Infinity`, `-Infinity` ili `NaN`.
4. **Nepodržan negativan broj posle drugog operatora (`5*-2`, `5+-2`)**: Unarni `-` radi samo na samom početku izraza, dok na bilo kojoj drugoj poziciji dovodi do `"ERROR"`.
5. **Nepodržane zagrade (`(2+3)*4`)**: Izrazi sa zagradama uvek vraćaju `"ERROR"`.
6. **Nepreciznost decimalnih proračuna (`1.1+2.2` → `3.3000002`)**: Korišćenje `float` tipa umesto `double` ili `BigDecimal` dovodi do grešaka zaokruživanja.
7. **Strogo prepoznavanje komande za izlaz (`exit`)**: Unos `"EXIT"` ili `"exit "` sa razmakom ne zatvara program već pokušava da ga izračuna i vraća `"ERROR"`.
8. **Neinformativna poruka o grešci**: Za svaku grešku pri parsiranju ispisuje se samo `"ERROR"`, bez informacije šta je pogrešno uneto.

---

## 3. Jedinični test (Unit test)

Za proveru metode za računanje kreiran je jedinični test u fajlu `CalculatorTest.java`, koji preko javne metode `Calculator.Run(...)` (koja poziva `evaluateExpression` i `Calculate`) proverava osnovne operacije, prioritet operacija i asocijativnost:

```java
public class CalculatorTest {

    public static void main(String[] args) {
        testCalculateExpression();
        System.out.println("Svi jedinicni testovi su uspesno prosli!");
    }

    public static void testCalculateExpression() {
        assertEquals("9.0", Calculator.Run("4+5"), "Sabiranje dva broja");
        assertEquals("33.0", Calculator.Run("10+5*4+3"), "Prioritet mnozenja nad sabiranjem");
        assertEquals("5.0", Calculator.Run("10-3-2"), "Asocijativnost oduzimanja sleva nadesno");
        assertEquals("15.0", Calculator.Run("10/2*3"), "Asocijativnost deljenja i mnozenja sleva nadesno");
        assertEquals("5.0", Calculator.Run("-5+10"), "Negativan pocetni operand");
    }

    private static void assertEquals(String expected, String actual, String testName) {
        if (!expected.equals(actual)) {
            throw new AssertionError(
                testName + " nije prosao: ocekivano " + expected + ", dobijeno " + actual
            );
        }
    }
}
```

Pokretanje testa (`javac Calculator.java CalculatorTest.java && java CalculatorTest`) prolazi uspešno sa izlazom:
`Svi jedinicni testovi su uspesno prosli!`
