
package ornitorrinco;

import java.util.Scanner;

public class OrniVerde extends PapaCastor  implements MamaPata {
    
  

    public OrniVerde(double LongCola, int velocidad) {
        super(LongCola, velocidad);
    }


    @Override
    public void tocarOrgano() {
        
        Scanner ent=new Scanner(System.in);
        System.out.println("DO RE MI ");
       // ent.nextLine(); //No es necesario guardar el resultado en String espera si no lo vas a usar:   ---- no me esta funcionando este metodo, solo me muestra do re mi, encontrar el error
        System.out.println("FA SO LA SI");
        
        //Evitar crear muchos Scanner dentro de los métodos si ya tienes uno en main.

/*Lo ideal: pasar el Scanner desde main como parámetro, para no abrir varios objetos.
  Ejemplo opcional:
  @Override 
  public void tocarOrgano(Scanner ent) {
  System.out.println("DO RE MI");
  ent.nextLine();
  System.out.println("FA SO LA SI");*/
     
    }
     
    @Override
    public void Tocarguitarra() {
        System.out.println("toca 3 cuerdas aleatorias ");
    } // por que este metodo tiene Mayuscula en la T ? 

    public void tocarGuitorgan(){
    
    super.tocarGuitarra();//usa el metodo de padre castor
    this.tocarOrgano(); //usa el metodo sobreescrito de mama pata que tengo en esta clase 
    
    
    System.out.println("cuac cuac");
    
    }
   
}
