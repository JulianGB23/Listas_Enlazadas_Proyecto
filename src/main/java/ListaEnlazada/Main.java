package ListaEnlazada;

public class Main {
    public static void main(String[] args) {
        ListaEnlazada<Integer> lista = new ListaEnlazada<Integer>();

        lista.agregarFinal(5);
        lista.agregarInicio(3);
        lista.agregarFinal(8);
        lista.agregar(1, 4);

        System.out.print("Lista inicial: ");
        lista.imprimirLista();


        lista.invertirContenido();
        System.out.print("Lista invertida: ");
        lista.imprimirLista();

        System.out.println("Valor en índice 2: " + lista.obtenerValorNodo(2));
        System.out.println("Posición del valor 8: " + lista.obtenerPosicionNodo(8));

        lista.eliminar(4);
        System.out.print("Después de eliminar 4: ");
        lista.imprimirLista();

        lista.modificarNodo(1, 7);
        System.out.print("Después de modificar índice 1 a 7: ");
        lista.imprimirLista();

        lista.ordenarLista();
        System.out.print("Después de ordenar: ");
        lista.imprimirLista();

        lista.borrarLista();
        System.out.println("¿Vacía?: " + lista.estaVacia());
    }
}
