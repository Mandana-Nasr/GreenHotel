public abstract class Växt {

    //Inkapsling: privata variabler som nås bara via getters.
    private String namn;
    private double höjd;


    //Abstrakt metod som visar på polymorfism- subklasser implementerar metoden.
    public abstract String vätskeInfo();

    //Konstruktor
    public Växt(String namn, double höjd) {
        this.namn = namn;
        this.höjd = höjd;
    }

    //Getter for namn
    public String getNamn() {
        return namn;
    }

    //Getter för höjd
    public double getHöjd() {
        return höjd;
    }
}
