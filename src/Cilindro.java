public class Cilindro extends Cerchio{

    private float altezza;

    public Cilindro(float radius, float areus, float height) {
        super(radius, areus);
        
        this.altezza = height;
    }
    
    public void setAltezza(float height){
        this.altezza = height;
    }
    public float volume(){
        // usa il metodo ereditato
        float vol = area() * altezza;

        return vol;
    }
}
