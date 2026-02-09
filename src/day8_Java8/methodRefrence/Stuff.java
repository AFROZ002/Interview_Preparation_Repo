package day8_Java8.methodRefrence;

public class Stuff {
    public  static  void doStuff(){
        System.out.println("Doing stuff...");
    }

    public  static  void threadTask(){

        for(int i=1;i<=10;++i){
            System.out.println(i*2);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
    public  void  printHundred(){
        for(int i=1;i<=100;++i){
            System.out.println(i);
        }
    }
}
