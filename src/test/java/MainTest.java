import tz.Main;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest{

    @Test void test1(){
        assertArrayEquals(new int[]{1, 2, 3}, Main.compressNumbers(new int[]{1, 1, 2, 2, 3}));
    }

    @Test void test2(){
        assertArrayEquals(new int[]{0,1,0}, Main.compressNumbers(new int[]{0, 0, 1, 1, 0}));
    }

    @Test void test3(){
        assertArrayEquals(new int[]{5}, Main.compressNumbers(new int[]{5, 5, 5, 5, 5}));
    }

    @Test void test4(){
        assertArrayEquals(new int[]{}, Main.compressNumbers(new int[]{}));
    }

    @Test void test5(){
        assertArrayEquals(new int[]{}, Main.compressNumbers(null));
    }
    @Test void test6(){
        assertArrayEquals(new int[]{5}, Main.compressNumbers(new int[]{5}));
    }
}
