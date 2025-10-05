
import java.util.Random;

public class Utilidades {


    public static void rellenarArrayAleatorio(int[] array) {
        Random rand = new Random();
        int max = Integer.MAX_VALUE / 10;
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(max) + 1;
        }
    }


    public static boolean esPrimoNaive(int num) {
        if (num < 2) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
