public class RowerDostawczy extends PojazdDostawczy {
    private int liczbaSkrzynek;
    private boolean czyElektryczny;

    public RowerDostawczy(String id, String marka, String strefa, double koszt, int skrzyneczki, boolean czyElektryczny) {
        super(id, marka, strefa, koszt);
        this.liczbaSkrzynek = skrzyneczki;
        this.czyElektryczny = czyElektryczny;
    }
    @Override
    public double obliczKosztDnia() {
        return czyElektryczny ? super.obliczKosztDnia() + 10.0 : super.obliczKosztDnia();
    }
    @Override
    public String pobierzOpisOperacyjny() {
        return "Transport lekki, miejski. Napęd elektryczny: " + (czyElektryczny ? "TAK" : "NIE");
    }
    public boolean isCzyElektryczny() { return czyElektryczny; }
    public void naladujBaterie() {
        System.out.println("Bateria w rowerze " + pobierzIdPojazdu() + " zostala naladowana do 100%.");
    }
}
