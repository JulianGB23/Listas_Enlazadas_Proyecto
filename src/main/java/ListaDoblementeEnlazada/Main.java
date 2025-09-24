package ListaDoblementeEnlazada;

public class Main {
    public static void main(String[] args) {
        ListaDoble<Integer> lista = new ListaDoble<>();

        lista.agregarFinal(10);
        lista.agregarInicio(5);
        lista.agregarFinal(20);
        lista.agregar(1, 7);

        System.out.print("Lista adelante: ");
        lista.imprimirLista();


        lista.invertirContenido();
        System.out.print("Lista invertida: ");
        lista.imprimirLista();

        System.out.print("Lista reversa: ");
        lista.imprimirListaReversa();

        lista.eliminar(7);
        System.out.print("Después de eliminar 7: ");
        lista.imprimirLista();

        lista.modificarNodo(1, 15);
        System.out.print("Después de modificar índice 1: ");
        lista.imprimirLista();

        lista.ordenarLista();
        System.out.print("Después de ordenar: ");
        lista.imprimirLista();

        lista.borrarLista();
        System.out.println("¿Vacía?: " + lista.estaVacia());
    }
}
