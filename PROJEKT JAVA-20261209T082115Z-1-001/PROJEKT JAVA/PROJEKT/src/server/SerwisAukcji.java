package server;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SerwisAukcji {
    private List<Konto> konta = new ArrayList<>();
    private List<Aukcja> aukcje = new ArrayList<>();
    private List<Oferta> oferty = new ArrayList<>();
    private List<String> kategorie = new ArrayList<>();
    private List<SluchaczZdarzen> sluchacze = new CopyOnWriteArrayList<>();
    private int nastepneId = 100;

    public SerwisAukcji() {
        konta.add(new Administrator("admin", "admin")); // konto startowe admina
        kategorie.add("Inne");
    }

    // ---------- sluchacze ----------
    public void dodajSluchacza(SluchaczZdarzen s) {
        sluchacze.add(s);
    }

    public void usunSluchacza(SluchaczZdarzen s) {
        sluchacze.remove(s);
    }

    // ---------- konta ----------
    public synchronized boolean zarejestruj(String login, String haslo) {
        if (znajdzKonto(login) != null) {
            return false; // taki login juz istnieje
        }
        konta.add(new Uzytkownik(login, haslo));
        return true;
    }

    // zwraca konto albo null, gdy dane zle lub konto zablokowane
    public synchronized Konto zaloguj(String login, String haslo) {
        Konto k = znajdzKonto(login);
        if (k == null || !k.sprawdzHaslo(haslo) || k.czyZablokowane()) {
            return null;
        }
        return k;
    }

    // ---------- aukcje ----------
    public synchronized int wystawAukcje(String login, String tytul, String opis,
            String kategoria, double cenaWywolawcza,
            int czasTrwaniaSekundy) {
        long koniec = System.currentTimeMillis() + czasTrwaniaSekundy * 1000L;
        Aukcja a = new Aukcja(nastepneId, tytul, opis, kategoria,
                cenaWywolawcza, koniec, login);
        nastepneId++;
        aukcje.add(a);
        return a.getId();
    }

    // ---------- licytacja ----------
    // zwraca null gdy oferta przyjeta, a w przeciwnym razie tekst bledu
    public synchronized String zlozOferte(String login, int idAukcji, double kwota) {
        Aukcja a = znajdzAukcje(idAukcji);
        if (a == null) {
            return "Nie ma takiej aukcji";
        }
        if (!a.czyAktywna() || a.czyCzasMinal()) {
            return "Aukcja nie jest aktywna";
        }
        if (a.getWlasciciel().equals(login)) {
            return "Nie mozna licytowac wlasnej aukcji";
        }
        if (kwota < a.getCenaBiezaca()) {
            return "Za niska kwota";
        }

        // oferta poprawna
        a.setCenaBiezaca(kwota);
        a.setWygrywajacy(login);
        oferty.add(new Oferta(login, idAukcji, kwota));

        for (SluchaczZdarzen s : sluchacze) {
            s.nowaCena(idAukcji, kwota, login);
        }
        return null;
    }

    // wywoluje to ZegarAukcji co sekunde
    public synchronized void zamknijZakonczoneAukcje() {
        for (Aukcja a : aukcje) {
            if (a.czyAktywna() && a.czyCzasMinal()) {
                a.setStatus(StatusAukcji.ZAKONCZONA);
                for (SluchaczZdarzen s : sluchacze) {
                    s.aukcjaZakonczona(a.getId(), a.getWygrywajacy(), a.getCenaBiezaca());
                }
            }
        }
    }

    // ---------- pomocnicze ----------
    private Konto znajdzKonto(String login) {
        for (Konto k : konta) {
            if (k.getLogin().equals(login)) {
                return k;
            }
        }
        return null;
    }

    private Aukcja znajdzAukcje(int id) {
        for (Aukcja a : aukcje) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }
}