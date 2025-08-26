package ornitorrinco;

public class OrniAzul extends PapaCastor {

    private int propulsion;
    private String nombre;
    
    public OrniAzul(double LongCola, int velocidad, int propulsion, String nombre) {
        super(LongCola, velocidad);
        this.nombre=nombre;
        if (propulsion < 5 || propulsion > 10) {
            throw new IllegalArgumentException("La propulsión debe de estar entre 5 y 10 km/s");
        }
        this.propulsion = propulsion;
    }

    public int getPropulsion() {
        return propulsion;
    }

    public void setPropulsion(int propulsion) {
        this.propulsion = propulsion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void nadar() {
        int vel = super.getVelocidad() + propulsion;

        System.out.println("nadando a propulsion " + vel);
    }

}
