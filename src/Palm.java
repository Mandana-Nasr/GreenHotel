public class Palm extends Växt implements Vätskebehov{

     /*
    Arv: Kaktus ärver från superklassen-Växt.
    Interface: Kaktus implementerar interfacet Vätskbehov.
    Polymorfism: vätskeInfo () anropas på ett Växt-objekt, men beroende på växtens typ körs rätt version.
    Inkapsling: variablerna (namn och höjd) är privata i superklassen-Växt och nås via getters.
    */

    //konstant
    private static final double DAGLIG_MÄNGD = 0.5;

    public Palm(String namn, double höjd) {
        super(namn, höjd);
    }

    @Override
    public String vätskeInfo() {
        double vattenMängd = getHöjd() * DAGLIG_MÄNGD;
        Vätsketyp vätskeTyp = Vätsketyp.KRANVATTEN;
        return getNamn() +" ska vattnas med " + vattenMängd + " liter "+ vätskeTyp+" per dag!";
    }

}
