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
            System.out.println("Los ornitoHermanos juntos al fin...");
        }
        List<OrniAzul> nadadores = new ArrayList<>();
        if (blue instanceof OrniAzul) {
            nadadores.add(blue);
        }
        if (blui instanceof OrniAzul) {
            nadadores.add(blui);
        }

        Comparator<PapaCastor> comparador = new Comparator<PapaCastor>() {
            @Override
            public int compare(PapaCastor a, PapaCastor b) {
                return Integer.compare(a.getVelocidad(), b.getVelocidad());
            }
        };
        Collections.sort(nadadores, comparador);
        Iterator<OrniAzul> it = nadadores.iterator();
        while (it.hasNext()) {
            System.out.println(it.hasNext());
        }
    }

}
