public class Cilindro extends Cerchio{

    private float altezza;
    private float vol;

    public Cilindro(float height) {
        super(radius);
        
        this.altezza = height;
    }
    
    public void setAltezza(float height){
        this.altezza = height;
    }

    public float volume(){
        // usa il metodo ereditato
        vol = area() * this.altezza;

        return vol;
    }
}
