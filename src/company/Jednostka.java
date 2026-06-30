package company;

public interface Jednostka {
    void wypiszInfo(int indent);
    Pracownik znajdzNajlepiejZarabiajacego();
    Pracownik znajdzNajgorzejZarabiajacego();
    double sumaPensji();
}
