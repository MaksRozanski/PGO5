import java.util.ArrayList;

public class CentrumFloty {
    private String nazwa;
    private ArrayList<PojazdDostawczy> pojazdy = new ArrayList<>();

    public CentrumFloty(String nazwa) {
        this.nazwa = nazwa;
    }

    public void dodajPojazd(PojazdDostawczy p) {
        pojazdy.add(p);
    }

    public void wypiszRaportFloty() {
        System.out.println("--- RAPORT FLOTY: " + nazwa + " ---");
        for (PojazdDostawczy p : pojazdy) {
            System.out.println(p.toString());
            System.out.println("Opis: " + p.pobierzOpisOperacyjny());
        }
    }

    public void wypiszPojazdyElektryczne() {
        System.out.println("\n--- LISTA POJAZDÓW ELEKTRYCZNYCH ---");
        for (PojazdDostawczy p : pojazdy) {
            if (p instanceof RowerDostawczy) {
                RowerDostawczy r = (RowerDostawczy) p;
                if (r.isCzyElektryczny()) {
                    System.out.println("Rower elektryczny ID: " + r.pobierzIdPojazdu());
                }
            }
        }
    }
    public double policzLacznyKosztDnia() {
        double suma = 0;
        for (PojazdDostawczy p : pojazdy) {
            suma += p.obliczKosztDnia();
        }
        return suma;
    }
}