//package day8_Java8.demo;
//
//public class ThreadDemo {
//    public static void main(String[] args) {
//
////        Runnable thread1=()->{
////            for(int i=1;i<=100;++i) {
////                System.out.println("Thread 1: " + i);
////
////                try {
////                    Thread.sleep(2000);
////
////                } catch (InterruptedException e) {
////                    e.printStackTrace();
////                }
////            }
////        };
////
////        Thread t1=new Thread(thread1);
////        t1.start();
////
//
//        Runnable thread2=()->{
//            for(int i=1;i<=10;i++){
//                System.out.println("Table Print of 2 : "+i*2);
//
//              try{
//                  Thread.sleep(2000);
//
//              }
//                catch (InterruptedException e){
//                    e.printStackTrace();
//
//                }
//            }
//        };
//
//        Thread t2=new Thread(thread2);
//        t2.start();
//
//    }
//}
