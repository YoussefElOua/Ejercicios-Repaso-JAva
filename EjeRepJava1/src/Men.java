
public class Men {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        boolean[] primos = new boolean[10];


        Utilidades.rellenarArrayAleatorio(numeros);


        long inicio = System.nanoTime();


        for (int i = 0; i < numeros.length; i++) {
            primos[i] = Utilidades.esPrimoNaive(numeros[i]);
        }

        long fin = System.nanoTime();
        long duracionNano = fin - inicio;
        long duracionMillis = duracionNano / 1_000_000;
        double duracionSeg = duracionNano / 1_000_000_000.0;

        // Mostramos los resultados
        System.out.println("Número\tPrimo");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + "\t" + primos[i]);
        }

        System.out.println("\nTiempo de ejecución:");
        System.out.println(duracionSeg + " segundos");
        System.out.println(duracionMillis + " milisegundos");
        System.out.println(duracionNano + " nanosegundos");
    }
}
