public class Kaktus extends Växt implements Vätskebehov {


    /*
    Arv: Kaktus ärver från superklassen-Växt.
    Interface: Kaktus implementerar interfacet Vätskbehov.
    Polymorfism: vätskeInfo () anropas på ett Växt-objekt, men beroende på växtens typ körs rätt version.
    Inkapsling: variablerna (namn och höjd) är privata i superklassen-Växt och nås via getters.
    */

    //konstant
    private static final double DAGLIG_MÄNGD = 0.02;


    public Kaktus(String namn, double höjd) {
        super(namn, höjd);
    }

    @Override
    public String vätskeInfo() {
        Vätsketyp vätskeTyp = Vätsketyp.MINERALVATTEN;
        return getNamn() + " ska vattnas med " + DAGLIG_MÄNGD + " liter " + vätskeTyp+ " per dag!";


    }
}
