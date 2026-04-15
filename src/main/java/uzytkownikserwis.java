public class uzytkownikserwis {

    public boolean czyLoginPoprawny(String login) {
        return login != null && !login.trim().isEmpty();
    }

    public boolean czyHasloPoprawne(String haslo) {
        return haslo != null && haslo.length() >= 6;
    }
}