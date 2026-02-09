package day8_Java8.stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMain1 {
    public static void main(String[] args) {

        List<Integer> l5= new ArrayList<>(Arrays.asList(2,4,50,21,49,39,49,59,50,69,75,78,88,99,100));

//        Opearation without Stream API

        List<Integer>en=new ArrayList<>();

        for(Integer i:l5){
            if(i%2==0){
                en.add(i);
            }
        }

        System.out.println(en);

//        Operation with Stream API

        Stream<Integer> stream=l5.stream();
      List<Integer>nl=stream.filter(i ->i%2==0).collect(Collectors.toList());


        System.out.println(nl);



        List<Integer>nl2=l5.stream().filter(i ->i%2==0).collect(Collectors.toUnmodifiableList());

        System.out.println(nl2);


    }
}
