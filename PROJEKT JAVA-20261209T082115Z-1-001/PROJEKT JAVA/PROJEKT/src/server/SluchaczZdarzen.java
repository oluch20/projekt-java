package server;

public interface SluchaczZdarzen {
    void nowaCena(int idAukcji, double cena, String prowadzacy);
    void aukcjaZakonczona(int idAukcji, String zwyciezca, double cena);
}