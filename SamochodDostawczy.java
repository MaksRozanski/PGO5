public class SamochodDostawczy extends PojazdDostawczy {
    private double ladownoscKg;
    private boolean czyChlodnia;

    public SamochodDostawczy(String id, String marka, String strefa, double koszt, double ladownosc, boolean czyChlodnia) {
        super(id, marka, strefa, koszt); // Wywołanie konstruktora rodzica
        this.ladownoscKg = ladownosc;
        this.czyChlodnia = czyChlodnia;
    }

    @Override
    public double obliczKosztDnia() {
        double koszt = super.getKosztBazowyDnia() + 50.0;
        return czyChlodnia ? koszt * 1.2 : koszt;
    }

    @Override
    public String pobierzOpisOperacyjny() {
        return "Transport ciężki. Chłodnia: " + (czyChlodnia ? "TAK" : "NIE");
    }

    public void wlaczTrybChlodniczy() {
        System.out.println("System chłodniczy uruchomiony dla pojazdu " + pobierzIdPojazdu());
    }
}

