public class Köttätare extends Växt implements Vätskebehov {

     /*
    Arv: Köttätare ärver från superklassen-Växt.
    Interface: Kaktus implementerar interfacet Vätskbehov.
    Polymorfism: vätskeInfo () anropas på ett Växt-objekt, men beroende på växtens typ körs rätt version.
    Inkapsling: variablerna (namn och höjd) är privata i superklassen-Växt och nås via getters.
    */

    private static final double BAS_PROTEIN=0.1;

    public Köttätare(String namn,double höjd){
        super(namn, höjd);
    }

    @Override
    public String vätskeInfo(){
        Vätsketyp vätskeTyp=Vätsketyp.PROTEINDRYCK;
        double proteinMängd= BAS_PROTEIN + (.2 *getHöjd());
        return getNamn() + " ska vattnas med " + proteinMängd+ " liter "+vätskeTyp +" per dag!";
    }


}
