import java.util.ArrayList;

public class Ejercicio1 {
    public static void main(String[] args) {
        ArrayList<Integer> arreglo = new ArrayList<>();
        int sumaPares = 0;
        int sumaImpares = 0;
        for (int i = 1; i < 11; i++) {
            arreglo.add(i);
            if(i%2 == 0){
                sumaPares += i;
            }else{
                sumaImpares += i;
            }
            System.out.println(arreglo.get(i-1));

            if(esPrimo(i)){
                System.out.println("Primo: " + i);
            }
        }
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);


    }
    public static boolean esPrimo(int n){
        if (n <= 1) return false;
        for (int i = 2; i < n ; i++) {
            if( n % i == 0) return false;
        }
        return true;
    }
}
