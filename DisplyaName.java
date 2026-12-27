import java.util.*;
class MyThread extends Thread{
    char[] arr=new char[10];
    int l;
    MyThread(String s){
        l=s.length();
        for(int i=0;i<l;i++){
            char s1=s.charAt(i);
            arr[i]=s1;
        }
    }
    public void run(){
        for(int i=0;i<l;i++){
            for(int j=0;j<l;j++);
            System.out.println(arr[i]);
            try{
                sleep(1000);
            }
            catch(Exception e){

            }
        }
    }
}
public class DisplyaName {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your Name:");
    String name=sc.next();
    MyThread t=new MyThread(name);
    System.out.println("Thread Starting to display.............");
    t.start();
    }
}
