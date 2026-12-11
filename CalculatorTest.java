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
