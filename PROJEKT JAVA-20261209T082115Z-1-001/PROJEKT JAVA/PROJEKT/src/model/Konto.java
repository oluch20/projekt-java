package model;

public abstract class Konto { // 2.1 enkapsulacja, polimorfizm
    private String login;
    private String haslo;
    private boolean zablokowane;

    public Konto(String login, String haslo) {
        this.login = login;
        this.haslo = haslo;
        this.zablokowane = false;
    }

    public String getLogin() { return login; }
    public boolean czyZablokowane() { return zablokowane; }
    public void setZablokowane(boolean zablokowane) { this.zablokowane = zablokowane; }
    public abstract String pobierzRole();

    public boolean sprawdzHaslo(String podaneHaslo) {
        return haslo.equals(podaneHaslo);
    }
}
