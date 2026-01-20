class Prime extends Thread{
    boolean isp=true;
    public void run() {
        for (int i = 2; i < 100; i++) {
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isp = false;
                }
            }
            if(isp){
                try{
                    System.out.println("Prime :"+ i);
                    Thread.sleep(250);
                }catch(InterruptedException e){

                }

            }
            isp=true;
        }

    }}
public class One {
//    public static void main(System []args){
//
//    }

}
