class Fi implements Runnable{
    int n1 = 0, n2=1;
    final int MAX = 20;
    public void run() {
        System.out.println("Fib: "+n1);
        System.out.println("Fib: "+n2);
        for(int i=2;i<MAX;i++){
            int n3 = n1+n2;
            try{
                System.out.println("fib:"+ n3);
                Thread.sleep(10);
            }catch(InterruptedException ie){

            }
            n1=n2;
            n2=n3;
        }
    }
}
public class Two {
    public static void main(System[]args){

    }
}
