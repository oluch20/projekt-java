package model;

public class Uzytkownik extends Konto { // 2.1 polimorfizm 

    public Uzytkownik(String login, String haslo) {
        super(login, haslo);
    }

    @Override
    public String pobierzRole() {
        return "UZYTKOWNIK";
    }
}