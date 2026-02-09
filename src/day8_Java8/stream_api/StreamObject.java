package day8_Java8.stream_api;

import java.util.stream.Stream;

public class StreamObject {

    public static void main(String[] args) {
        Stream<Object>stream= Stream.empty();

        String name[]={"Afroz alam","Mahesh Ganjaswag", "Rdx Sir","Muzafar kazi"};
        Stream<String>stream1=Stream.of(name);

        stream1.forEach(e -> System.out.print(e));
    }
}
