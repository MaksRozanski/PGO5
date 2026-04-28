import java.util.Objects;

public class PojazdDostawczy {
    private String idPojazdu;
    private String marka;
    private String strefa;
    private double kosztBazowyDnia;

    public PojazdDostawczy(String idPojazdu, String marka, String strefa, double kosztBazowyDnia) {
        this.idPojazdu = idPojazdu;
        this.marka = marka;
        this.strefa = strefa;
        this.kosztBazowyDnia = kosztBazowyDnia;
    }
    public final String pobierzIdPojazdu() {
        return idPojazdu;
    }
    public double obliczKosztDnia() {
        return kosztBazowyDnia;
    }

    public String pobierzOpisOperacyjny() {
        return "Standardowy pojazd dostawczy w strefie: " + strefa;
    }
    @Override
    public String toString() {
        return String.format("[%s] Marka: %s, Strefa: %s, Koszt: %.2f zł",
                idPojazdu, marka, strefa, obliczKosztDnia());
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PojazdDostawczy)) return false;
        PojazdDostawczy that = (PojazdDostawczy) o;
        return Objects.equals(idPojazdu, that.idPojazdu);
    }
    public String getMarka() { return marka; }
    public double getKosztBazowyDnia() { return kosztBazowyDnia; }
}
