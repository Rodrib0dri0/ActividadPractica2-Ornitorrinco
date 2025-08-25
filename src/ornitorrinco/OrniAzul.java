package ornitorrinco;

public class OrniAzul extends PapaCastor {

    private int propulsion;

    public OrniAzul(double LongCola, int velocidad, int propulsion) {
        super(LongCola, velocidad);
        if (propulsion < 5 || propulsion > 10) {
            throw new IllegalArgumentException("La propulsión debe de estar entre 5 y 10 km/s");
        }
        this.propulsion = propulsion;
    }

    @Override
    public void nadar() {
        int vel = super.getVelocidad() + propulsion;

        System.out.println("nadando a propulsion " + vel);
    }

}
