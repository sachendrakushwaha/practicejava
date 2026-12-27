class MyThread extends Thread{
    DTask t;
    MyThread(String s,DTask a){
        super(s);
        t=a;
        start();
    }
    public void run(){
        t.work(getName());
    }
}
class DTask{
    synchronized void work(String s){
        for(int i=1;i<=5;i++){
            System.out.println(s+"Thread here");
            try{
                Thread.sleep(1000);
            }catch(Exception e){}
        }
    }
}
class Synchro {
public static void main(String kushwahaji[]){
    DTask t=new DTask();
    MyThread t1=new MyThread("mihir", t);
    MyThread t2=new MyThread("dihir", t);
    MyThread t3=new MyThread("kihir", t);
    MyThread t4=new MyThread("tihir", t);
    try{
        t1.join();
        t2.join();
        t3.join();
        t4.join();
    }
    catch(Exception ex){

    }
    System.out.println("Main Thread exit..............");
}    
}
