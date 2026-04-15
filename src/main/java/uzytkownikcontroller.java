public class uzytkownikcontroller {

    private final uzytkownikrepozytorium repo;
    private final uzytkownikserwis serwis;

    public uzytkownikcontroller(uzytkownikrepozytorium repo, uzytkownikserwis serwis) {
        this.repo = repo;
        this.serwis = serwis;
    }

    public boolean zapiszUzytkownika(String login, String haslo) {
        if (!serwis.czyLoginPoprawny(login) || !serwis.czyHasloPoprawne(haslo)) {
            return false;
        }

        try {
            repo.zapisz(login, haslo);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}