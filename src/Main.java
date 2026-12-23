import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        int a = 100;
        int b = 75;

        while (b != 0) {
            int rem = a%b;
            a = b;
            b = rem;
        }
        System.out.println(a);
    }

}