package model;

public class Administrator extends Konto {// 2.1 polimorfizm

    public Administrator(String login, String haslo) {
        super(login, haslo);
    }
    @Override
    public String pobierzRole() {
        return "ADMINISTRATOR";
    }

}
