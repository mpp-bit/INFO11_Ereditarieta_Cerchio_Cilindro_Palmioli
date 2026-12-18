import java.IO.*;

public class Main{

    public void main() throws IOExeption{

        Cerchio c1 = new Cerchio(12);

        Cilindro c2 = new Cilindro(12, 9);

        System.out.println("Area del cerchio: " + c1.area());
        System.out.println("Circonferenza del cerchio: " + c1.circonferenza());
        System.out.println("Volume del cilindro: " + c2.vol());
    }
}