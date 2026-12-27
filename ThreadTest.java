public class ThreadTest extends Thread {
    public void run(){
        for(int b=-128;b<128;b++){
            System.out.println(b);
        }
    }
    public static void main(String[] args){
        ThreadTest a=new ThreadTest();
        ThreadTest b=new ThreadTest();
        ThreadTest c=new ThreadTest();
        a.start();
      
        b.start();
        
        c.start();
       
    }
    
}
