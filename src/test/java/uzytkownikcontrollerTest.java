import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class uzytkownikcontrollerTest {

    private uzytkownikrepozytorium mockRepo;
    private uzytkownikserwis mockSerwis;
    private uzytkownikcontroller controller;

    @BeforeEach
    void setUp() {
        mockRepo = mock(uzytkownikrepozytorium.class);
        mockSerwis = mock(uzytkownikserwis.class);
        controller = new uzytkownikcontroller(mockRepo, mockSerwis);
    }

    @Test
    void testPoprawnyZapis() {
        when(mockSerwis.czyLoginPoprawny("ala")).thenReturn(true);
        when(mockSerwis.czyHasloPoprawne("123456")).thenReturn(true);

        boolean wynik = controller.zapiszUzytkownika("ala", "123456");

        assertTrue(wynik);
        verify(mockRepo).zapisz("ala", "123456");
    }

    @Test
    void testNiepoprawneDane() {
        when(mockSerwis.czyLoginPoprawny("")).thenReturn(false);

        boolean wynik = controller.zapiszUzytkownika("", "123456");

        assertFalse(wynik);
        verify(mockRepo, never()).zapisz(anyString(), anyString());
    }

    @Test
    void testBladBazyDanych() {
        when(mockSerwis.czyLoginPoprawny("ala")).thenReturn(true);
        when(mockSerwis.czyHasloPoprawne("123456")).thenReturn(true);

        doThrow(new RuntimeException("Brak DB"))
                .when(mockRepo).zapisz("ala", "123456");

        boolean wynik = controller.zapiszUzytkownika("ala", "123456");

        assertFalse(wynik);
    }
}