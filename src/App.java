public class App {
    public static void main(String[] args) throws Exception {
         ArrayQueue<Customer> queue = new ArrayQueue<>(10);

        queue.enqueue(new Customer(1, "Ana"));
        queue.enqueue(new Customer(2, "Luis"));
        queue.enqueue(new Customer(3, "Maya"));
        queue.enqueue(new Customer(4, "Carlos"));
        queue.enqueue(new Customer(5, "Lucia"));

        System.out.println("Antes de invertir:");
        System.out.println(queue);
        int antes = queue.size();

        queue.reverse();
        System.out.println("Despues de invertir:");
        System.out.println(queue);
        int despues = queue.size();

        System.out.println("Elementos antes = " + antes + ", elementos despues = " + despues);
    }
}
