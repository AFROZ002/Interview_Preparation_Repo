package day8_Java8.demo;

public class MyInterfaceImpl {
    public static void main(String[] args) {
        MyInterface mi=new MyInterface() {
            @Override
            public void greet(String name) {
                System.out.println("Hello, " + name + "!");
            }
        };
        mi.greet("AlamBhai");


        System.out.println(mi.getClass().getName());


    }
}
