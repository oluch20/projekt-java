package model;

public class Aukcja { // 2.1 enkapsulacja
    private int id;
    private String tytul;
    private String opis;
    private String kategoria;
    private double cenaBiezaca;
    private long czasKonca; //moment konca w milisekundach
    private StatusAukcji status;
    private String wlasciciel; //login uzytkownika lub admina
    private String wygrywajacy; //login uzytkownika ktory obecnie wygrywa aukcje

    public Aukcja(int id, String tytul, String opis, String kategoria,
                  double cenaWywolawcza, long czasKonca, String wlasciciel) {
        this.id = id;
        this.tytul = tytul;
        this.opis = opis;
        this.kategoria = kategoria;
        this.cenaBiezaca = cenaWywolawcza;
        this.czasKonca = czasKonca;
        this.wlasciciel = wlasciciel;
        this.status = StatusAukcji.AKTYWNA;
        this.wygrywajacy = null;
    }

    public boolean czyAktywna() {
        return status == StatusAukcji.AKTYWNA; // sprawdza czy aukcja dalej ma status AKTYWNA
    }

    public boolean czyCzasMinal() {
        return System.currentTimeMillis() >= czasKonca; //sprawdza czy aukcja zakonczyla sie
    }

//GETTERY
    public int getId() {
        return id;
    }

    public String getTytul() {
        return tytul;
    }

    public String getOpis() {
        return opis;
    }

    public String getKategoria() {
        return kategoria;
    }

    public double getCenaBiezaca() {
        return cenaBiezaca;
    }

    public long getCzasKonca() {
        return czasKonca;
    }

    public StatusAukcji getStatus() {
        return status;
    }

    public String getWlasciciel() {
        return wlasciciel;
    }

    public String getWygrywajacy() {
        return wygrywajacy;
    }
// SETTERY
    public void setCenaBiezaca(double cena) {
        this.cenaBiezaca = cena;
    }

    public void setWygrywajacy(String login) {
        this.wygrywajacy = login;
    }

    public void setStatus(StatusAukcji status) {
        this.status = status;
    }

}
