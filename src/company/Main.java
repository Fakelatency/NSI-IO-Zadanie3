package company;

public class Main {
    public static void main(String[] args) {
        Dzial zarzad = new Dzial("Zarząd Główny");
        
        Dzial dzialIT = new Dzial("Dział IT");
        Dzial dzialHR = new Dzial("Dział HR");
        Dzial dzialMarketing = new Dzial("Dział Marketingu");
        
        Dzial zespolFrontend = new Dzial("Zespół Frontend");
        Dzial zespolBackend = new Dzial("Zespół Backend");

        zarzad.dodajJednostke(dzialIT);
        zarzad.dodajJednostke(dzialHR);
        zarzad.dodajJednostke(dzialMarketing);
        
        dzialIT.dodajJednostke(zespolFrontend);
        dzialIT.dodajJednostke(zespolBackend);

        // Pracownicy HR
        dzialHR.dodajJednostke(new Pracownik(101, "Anna", "Kowalska", "123-456-789", 7500.0));
        dzialHR.dodajJednostke(new Pracownik(102, "Jan", "Nowak", "987-654-321", 6800.0));

        // Pracownicy Marketingu
        dzialMarketing.dodajJednostke(new Pracownik(201, "Piotr", "Wiśniewski", "111-222-333", 8200.0));

        // Pracownicy Frontend
        zespolFrontend.dodajJednostke(new Pracownik(301, "Kasia", "Zielińska", "444-555-666", 11000.0));
        zespolFrontend.dodajJednostke(new Pracownik(302, "Michał", "Wójcik", "777-888-999", 10500.0));

        // Pracownicy Backend
        zespolBackend.dodajJednostke(new Pracownik(401, "Tomasz", "Kowalczyk", "000-111-222", 14000.0));
        zespolBackend.dodajJednostke(new Pracownik(402, "Agnieszka", "Kamińska", "333-444-555", 13500.0));
        zespolBackend.dodajJednostke(new Pracownik(403, "Krzysztof", "Lewandowski", "666-777-888", 16000.0)); // Najwięcej
        
        // Dodatkowy stażysta bezpośrednio w IT
        dzialIT.dodajJednostke(new Pracownik(501, "Marek", "Dąbrowski", "999-000-111", 4500.0)); // Najmniej

        System.out.println("STRUKTURA FIRMY:");
        System.out.println("================================================================");
        zarzad.wypiszInfo(0);
        System.out.println("================================================================\n");

        System.out.println("ANALIZA KOSZTÓW I PENSJI:");
        System.out.println("Całkowity koszt pensji w firmie: " + String.format("%.2f PLN", zarzad.sumaPensji()));
        System.out.println("Całkowity koszt pensji w dziale IT: " + String.format("%.2f PLN", dzialIT.sumaPensji()));
        System.out.println("Całkowity koszt pensji w dziale HR: " + String.format("%.2f PLN", dzialHR.sumaPensji()));
        
        System.out.println();
        
        Pracownik najbogatszy = zarzad.znajdzNajlepiejZarabiajacego();
        Pracownik najbiedniejszy = zarzad.znajdzNajgorzejZarabiajacego();
        
        if (najbogatszy != null) {
            System.out.println("Pracownik o najwyższej pensji: " + najbogatszy);
        }
        
        if (najbiedniejszy != null) {
            System.out.println("Pracownik o najniższej pensji: " + najbiedniejszy);
        }
    }
}
