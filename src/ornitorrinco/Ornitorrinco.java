package ornitorrinco;

import java.util.*;

public class Ornitorrinco {

    public static void main(String[] args) {

        OrniVerde pechin = new OrniVerde(5.5, 10);

        pechin.tocarGuitarra();
        pechin.tocarGuitorgan();

        OrniAzul blue = new OrniAzul(4.5, 6, 8, "blue");

        blue.nadar();
        blue.tocarGuitarra();

        OrniAzul blui = new OrniAzul(4, 7, 7, "blui");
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
        List<OrniAzul> mejoresNadadores = new ArrayList<>();
        if (blue instanceof OrniAzul) {
            mejoresNadadores.add(blue);
        }
        if (blui instanceof OrniAzul) {
            mejoresNadadores.add(blui);
        }

        Comparator<OrniAzul> comparador = new Comparator<OrniAzul>() {

            @Override
            public int compare(OrniAzul t, OrniAzul t1) {
                return Integer.compare(t.getPropulsion(), t1.getPropulsion());
            }
        };

        Collections.sort(mejoresNadadores, comparador);

        Iterator<OrniAzul> it = mejoresNadadores.iterator();

        System.out.println("----------TOP 2---------");
        while (it.hasNext()) {
            OrniAzul orni = it.next();
            System.out.println(orni.getNombre() + " Propulsion: " + orni.getPropulsion());

        }
    }

}
