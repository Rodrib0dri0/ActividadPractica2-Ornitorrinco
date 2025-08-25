
package ornitorrinco;


public class Ornitorrinco {

   
    public static void main(String[] args) {
        
        
        
        
        /*
     
	Luego en la Main Class, crear 3 instancias, 1 de orniVerde, y 2 de orniAzul (
        sus hermanos blue y blui), haga que cada orni ejecute 
        TODAS sus habilidades de nado, y musicales. Ponle tu nombre al orniVerde.

*/

        OrniVerde pechin= new OrniVerde (5.5,10);
        
        pechin.Tocarguitarra();
        pechin.tocarGuitorgan();
        
        OrniAzul blue= new OrniAzul(4.5,6,8);
        
        blue.nadar();
        blue.tocarGuitarra();
        
        OrniAzul blui= new OrniAzul(4,6,7);
        blui.nadar();
        blui.tocarGuitarra();
        
        
    }
    
}
