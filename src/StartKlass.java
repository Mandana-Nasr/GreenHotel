import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class StartKlass {

    public StartKlass() {
        boolean forsatt=true;

        //Skapar en lista med Växt-objekt
        List<Växt> växtList = new ArrayList<>();
        Kaktus k = new Kaktus("Igge", 0.2);
        Palm p = new Palm("Laura", 5);
        Köttätare m = new Köttätare("Meatloaf", 0.7);
        Palm o = new Palm("Olof", 1);
        växtList.add(k);
        växtList.add(p);
        växtList.add(m);
        växtList.add(o);


        do {
            boolean växtHittad = false;
            String vattenMängd = "";

            String inputNamn = JOptionPane.showInputDialog("Vilken växt ska få vätska?");


            //Om användaren avbryter eller stänger dialogen så avslutas loopen
            if(inputNamn==null){
                forsatt=false;
                break;
            }

            if (inputNamn.isEmpty()) {
                JOptionPane.showConfirmDialog(null, "Du har glömt mata in namnet!", "TÖMT", JOptionPane.YES_NO_OPTION);
                continue;
            } else {

                for (Växt i : växtList) {
                    if (inputNamn.equals(i.getNamn())) {
                        växtHittad = true;
                        vattenMängd = i.vätskeInfo();  //Polymorfism metodanropning
                        break;

                    }
                }
                if (växtHittad) {
                    JOptionPane.showMessageDialog(null, vattenMängd);
                    int option= JOptionPane.showConfirmDialog(null, "Vill du söka en till växt?");
                    if (option==JOptionPane.NO_OPTION) {
                        forsatt = false;
                    }
                } else {
                    JOptionPane.showConfirmDialog(null, "Denna växt är inte registrerad på GreenHotell!");
                }
            }
        } while (forsatt);


    }


        public static void main (String[]args){

            StartKlass startKlass = new StartKlass();

        }

    }
