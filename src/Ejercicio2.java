import java.lang.reflect.Array;
import java.util.ArrayList;

public class Ejercicio2 {
    public static void main(String[] args) {
        ArrayList<String> arreglo = new ArrayList<>();
        arreglo.add("Salomon");
        arreglo.add("Juan");
        arreglo.add("Carlos");
        arreglo.add("Alberto");
        arreglo.add("Esteban");

        //Imprimir nombres y posicion
        for (int i = 0; i < arreglo.size() ; i++) {
            System.out.println("Nombre: " + arreglo.get(i) + " Indice: " + arreglo.indexOf(arreglo.get(i)));
        }

        arreglo.add("Maria");
        arreglo.addFirst("Tatiana");
        System.out.println(arreglo);

        arreglo.remove(3);
        arreglo.removeLast();
        //repetido no pasa nada
        arreglo.add("Juan");
        //No se produce nada
        arreglo.remove("Tatianaaa");
        System.out.println(arreglo);

        //Se borra la primera incidencia
        arreglo.remove("Juan");
        System.out.println(arreglo);

        arreglo.clear();
        System.out.println(arreglo);

        //out of bounds exception
        if (!arreglo.isEmpty()){
            arreglo.remove(1);
        }

        //out of bounds size 0 index 3
        arreglo.add(3, "ultimojuan");


    }
}
