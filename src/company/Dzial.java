package company;

import java.util.ArrayList;
import java.util.List;

public class Dzial implements Jednostka {
    private String nazwa;
    private List<Jednostka> podwladni;

    public Dzial(String nazwa) {
        this.nazwa = nazwa;
        this.podwladni = new ArrayList<>();
    }

    public void dodajJednostke(Jednostka jednostka) {
        podwladni.add(jednostka);
    }

    public void usunJednostke(Jednostka jednostka) {
        podwladni.remove(jednostka);
    }

    @Override
    public void wypiszInfo(int indent) {
        String indentStr = " ".repeat(indent);
        System.out.println(indentStr + "+ Dział: " + nazwa);
        for (Jednostka j : podwladni) {
            j.wypiszInfo(indent + 4);
        }
    }

    @Override
    public Pracownik znajdzNajlepiejZarabiajacego() {
        Pracownik maxPracownik = null;
        for (Jednostka j : podwladni) {
            Pracownik p = j.znajdzNajlepiejZarabiajacego();
            if (p != null) {
                if (maxPracownik == null || p.getPensja() > maxPracownik.getPensja()) {
                    maxPracownik = p;
                }
            }
        }
        return maxPracownik;
    }

    @Override
    public Pracownik znajdzNajgorzejZarabiajacego() {
        Pracownik minPracownik = null;
        for (Jednostka j : podwladni) {
            Pracownik p = j.znajdzNajgorzejZarabiajacego();
            if (p != null) {
                if (minPracownik == null || p.getPensja() < minPracownik.getPensja()) {
                    minPracownik = p;
                }
            }
        }
        return minPracownik;
    }

    @Override
    public double sumaPensji() {
        double suma = 0;
        for (Jednostka j : podwladni) {
            suma += j.sumaPensji();
        }
        return suma;
    }
}
