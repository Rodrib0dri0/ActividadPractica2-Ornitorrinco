
package ornitorrinco;


public class OrniAzul extends PapaCastor {
    
    private int propulsion;

    public OrniAzul(double LongCola, int velocidad, int propulsion) {
        super(LongCola, velocidad);
        this.propulsion=propulsion;
    }

    //me falta valida que la propulsion este entre 5 y 10 km, luego en el main pedimos al usuario
    //que introduzca la propulsion y guardamos lo que ponga en una variable propulsion
    //luego creamos al ornitorrinco y le pasamos los datos, incluidas la propulsion y luego llamamos al metodo
    
     @Override
    public void nadar() {
        
           
         int vel= super.getVelocidad()+propulsion;
         
         System.out.println("nadando a propulsion "+vel);
    }
    
   
}
