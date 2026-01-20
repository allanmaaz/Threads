public class PrimeandFibThread {
    public static void main(String[] args) {

        Thread mainThread = Thread.currentThread();

        System.out.println("Id of Main Thread: " + mainThread.getId());
        System.out.println("Name of main Thread: " + mainThread.getName());
        System.out.println("Default Priority of Main Thread: " + mainThread.getPriority());

        mainThread.setName("ThreadMainClass");
        mainThread.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Name of main Thread after changing: " + mainThread.getName());
        System.out.println("Priority of main thread after changing: " + mainThread.getPriority());

        Prime prime = new Prime();
        prime.setName("primeThread");
        prime.start();

        Fi fibonacci = new Fi();
        Thread fib = new Thread(fibonacci, "fiboThread");
        fib.start();

        System.out.println("child-Thread1: " + prime);
        System.out.println("child-Thread2: " + fib);

        System.out.println("primeThread is Alive??: " + prime.isAlive());
    }
}
