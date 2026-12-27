class MyThread extends Thread{
    public void run(){
        for(int i=65;i<90;i++){
            System.out.print((char)i);
            try{
                sleep(1000);
            }
            catch(Exception e){
                System.out.print(e.getMessage());
            }
        }
    }
}
public class MainThread {
    public static void main(String kushwahaji[]){
        MyThread t=new MyThread();
        System.out.println("Thread Starting Alphabets............");
        t.start();
    }
}
