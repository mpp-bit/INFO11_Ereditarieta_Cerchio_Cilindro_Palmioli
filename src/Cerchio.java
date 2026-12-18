/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Matteo Palmioli
 * @version 1.0
 */

//import java.math.*;

public class Cerchio {

    private float raggio;
    private float area;


    public Cerchio(float radius){

        this.raggio = radius;
    }

    public float getRaggio(){

        return this.raggio;
    }


    public void setRaggio(float radius){
        this.raggio = radius;
    }
    
    // Metodo per calcolare l'area del cerchio
    public float area(){

        this.area = (float) (Math.PI * (raggio*raggio));

        return area;
    }

    // Metodo per calcolare la circonferenza
    public float circonferenza(){
        float circonferenza = (float) (2 * raggio * Math.PI);
        return circonferenza;
    }
}
