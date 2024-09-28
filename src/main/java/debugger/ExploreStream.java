package debugger;

import java.util.stream.Stream;

public class ExploreStream {

    public static void main(String[] args) {
        var result = Stream.of(1, 2, 3, 4, 2, 6, 1)
                .filter(n -> n >= 3)
                // .peek(System.out::println)
                .map(n -> n * 2)
                .toList();
    }

}
