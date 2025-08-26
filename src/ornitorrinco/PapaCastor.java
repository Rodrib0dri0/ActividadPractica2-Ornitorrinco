package ornitorrinco;

public class PapaCastor {

    private double LongCola;
    private int velocidad;

    public PapaCastor(double LongCola, int velocidad) {
        this.LongCola = LongCola;
        this.velocidad = velocidad;
    }

    public double getLongCola() {
        return LongCola;
    }

    public void setLongCola(double LongCola) {
        this.LongCola = LongCola;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    @Override
    public String toString() {
        return "PapaCastor{" + "LongCola=" + LongCola + ", velocidad=" + velocidad + '}';
    }

    public void tocarGuitarra() {

        for (int i = 0; i < 3; i++) {

            int cuerda = (int) (Math.random() * 6) + 1;
            System.out.println("toca cuerda " + cuerda);
        }
    }

    public void nadar() {

        System.out.println("Papa castor nadando");

    }

}
