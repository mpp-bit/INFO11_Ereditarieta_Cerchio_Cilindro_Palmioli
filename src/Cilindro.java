public class Cilindro extends Cerchio{

    private float altezza;
    private float vol;

    public Cilindro(float height, float raggio) {
        super(raggio);
        
        this.altezza = height;
    }

    public float getAltezza(){

        return this.altezza;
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
