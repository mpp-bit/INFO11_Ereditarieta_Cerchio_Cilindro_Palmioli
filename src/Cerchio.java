/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Matteo Palmioli
 * @version 1.0
 */
public class Cerchio {

    private float raggio;
    private float area;


    public Cerchio(float radius, float areus){

        this.raggio = radius;
        this.area = areus;
    }

    public float area(){

        this.area = (float) (3.14 * (raggio*raggio));

        return area;
    }
}
