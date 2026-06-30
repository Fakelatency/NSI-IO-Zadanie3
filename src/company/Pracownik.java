package company;

public class Pracownik implements Jednostka {
    private String imie;
    private String nazwisko;
    private String telefon;
    private int id;
    private double pensja;

    public Pracownik(int id, String imie, String nazwisko, String telefon, double pensja) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.telefon = telefon;
        this.pensja = pensja;
    }

    public double getPensja() {
        return pensja;
    }

    @Override
    public void wypiszInfo(int indent) {
        String indentStr = " ".repeat(indent);
        System.out.printf("%s- Pracownik [ID: %d] %s %s, Tel: %s, Pensja: %.2f PLN%n",
                indentStr, id, imie, nazwisko, telefon, pensja);
    }

    @Override
    public Pracownik znajdzNajlepiejZarabiajacego() {
        return this;
    }

    @Override
    public Pracownik znajdzNajgorzejZarabiajacego() {
        return this;
    }

    @Override
    public double sumaPensji() {
        return pensja;
    }

    @Override
    public String toString() {
        return imie + " " + nazwisko + " (Pensja: " + pensja + " PLN)";
    }
}
