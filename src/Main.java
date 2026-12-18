import java.io.*;

public class Main{

    public void main() throws IOException{

        Cerchio c1 = new Cerchio(12);

        Cilindro c2 = new Cilindro(12, 9);

        System.out.println("Raggio del cerchio: " + c1.getRaggio());
        System.out.println("Altezza del cilindro: " + c2.getAltezza());
        System.out.println("Area del cerchio: " + c1.area());
        System.out.println("Circonferenza del cerchio: " + c1.circonferenza());
        System.out.println("Volume del cilindro: " + c2.volume());
    }
}