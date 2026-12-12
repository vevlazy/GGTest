package tz;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 1, 2, 2, 3};
        compressNumbers(array);
    }
    public static int[] compressNumbers(int[] array){
        if (array ==null||array.length==0) return new int[0];
        return IntStream.range(0,array.length)
                .filter(i->i==0|| array[i] != array[i-1])
                .map(i->array[i])
                .toArray();
    }
}