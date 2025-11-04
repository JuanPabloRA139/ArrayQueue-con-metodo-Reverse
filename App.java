import java.util.ArrayDeque;

public class App {
    public static void main(String[] args) throws Exception {

        ArrayQueue<Customer> lista = new ArrayQueue<>();
        Customer c1 = new Customer("1", "Pedro");
        Customer c2 = new Customer("2", "s");
        Customer c3 = new Customer("3", "b");
        Customer c4 = new Customer("4", "f");
        Customer c5 = new Customer("5", "e");
        lista.offer(c1);
        lista.offer(c2);
        lista.offer(c3);
        lista.offer(c4);
        lista.offer(c5);
        
        lista.println();
        lista.reverse();
        lista.println();


    }
}
