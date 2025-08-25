package ornitorrinco;

import java.util.Scanner;

public class OrniVerde extends PapaCastor implements MamaPata {

    public OrniVerde(double LongCola, int velocidad) {
        super(LongCola, velocidad);
    }

    @Override
    public void tocarOrgano() {

        Scanner ent = new Scanner(System.in);
        System.out.println("DO RE MI ");
        ent.nextLine();
        System.out.println("FA SO LA SI");
    }

    @Override
    public void tocarGuitarra() {
        super.tocarGuitarra();
    }

    public void tocarGuitorgan() {

        super.tocarGuitarra();//usa el metodo de padre castor
        this.tocarOrgano(); //usa el metodo sobreescrito de mama pata que tengo en esta clase 

        System.out.println("cuac cuac...!");

    }

}
