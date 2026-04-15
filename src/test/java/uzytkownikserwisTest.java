import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class uzytkownikserwisTest {

    private final uzytkownikserwis serwis = new uzytkownikserwis();

    @Test
    void testPoprawnyLogin() {
        assertTrue(serwis.czyLoginPoprawny("ala"));
    }

    @Test
    void testPustyLogin() {
        assertFalse(serwis.czyLoginPoprawny(""));
    }

    @Test
    void testPoprawneHaslo() {
        assertTrue(serwis.czyHasloPoprawne("123456"));
    }

    @Test
    void testZaKrotkieHaslo() {
        assertFalse(serwis.czyHasloPoprawne("123"));
    }
}