package model;

public class Oferta {

    private String login;
    private int idAukcji;
    private double kwota;
    private long czas;

    public Oferta(String login, int idAukcji, double kwota) {
        this.login = login;
        this.idAukcji = idAukcji;
        this.kwota = kwota;
        this.czas = System.currentTimeMillis();
    }

    public long getCzas() {
        return czas;
    }

    public double getKwota() {
        return kwota;
    }

    public int getIdAukcji() {
        return idAukcji;
    }

    public String getLogin() {
        return login;
    }
}
