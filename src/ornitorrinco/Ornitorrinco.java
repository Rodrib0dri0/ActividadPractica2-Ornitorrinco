package ornitorrinco;

import java.util.*;

public class Ornitorrinco {

    public static void main(String[] args) {

        OrniVerde pechin = new OrniVerde(5.5, 10);

        pechin.tocarGuitarra();
        pechin.tocarGuitorgan();

        OrniAzul blue = new OrniAzul(4.5, 6, 8);

        blue.nadar();
        blue.tocarGuitarra();

        OrniAzul blui = new OrniAzul(4, 6, 7);
        blui.nadar();
        blui.tocarGuitarra();

        try {
            PapaCastor[] hermanos = new PapaCastor[3];
            hermanos[0] = blue;
            hermanos[1] = pechin;
            hermanos[2] = blui;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice fuera de rango.");
        } finally {
            System.out.println("Los ornito hermanos juntos al fin...");
        }
        List<OrniAzul> nadadores = new ArrayList<>();
        if (blue instanceof OrniAzul) {
            nadadores.add(blue);
        }
        if (blui instanceof OrniAzul) {
            nadadores.add(blui);
        }

        Comparator<OrniAzul> comparador = new Comparator<OrniAzul>() {
 
            @Override
            public int compare(OrniAzul t, OrniAzul t1) {
                return Integer.compare(t.getVelocidad(), t1.getVelocidad());
            }
        };
        
        Collections.sort(nadadores, comparador);
        
        Iterator<OrniAzul> it = nadadores.iterator();
        
        while (it.hasNext()) {
            OrniAzul orni = it.next();
            System.out.println(orni);
        }
    }

}
