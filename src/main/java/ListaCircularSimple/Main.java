package ListaCircularSimple;

public class Main {
    public static void main(String[] args) {
        ListaCircular<Integer> lista = new ListaCircular<>();

        lista.agregarFinal(10);
        lista.agregarFinal(20);
        lista.agregarFinal(30);
        lista.agregarInicio(5);

        System.out.println("Lista Circular:");
        lista.imprimirLista();


        lista.invertirContenido();
        System.out.println("Lista invertida:");
        lista.imprimirLista();

        System.out.println("Eliminar 20:");
        lista.eliminar(20);
        lista.imprimirLista();

        System.out.println("Recorrer con Iterator:");
        for (Integer num : lista) {
            System.out.print(num + " ");
        }
    }
}
