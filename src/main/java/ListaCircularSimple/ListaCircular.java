package ListaCircularSimple;


import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaCircular<T extends Comparable<T>> implements Iterable<T> {
    private NodoCircular<T> cabeza;
    private NodoCircular<T> cola;
    private int tamaño;

    public ListaCircular() {
        cabeza = null;
        cola = null;
        tamaño = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamaño() {
        return tamaño;
    }

    // --- Métodos ---
    public void agregarInicio(T valor) {
        NodoCircular<T> nuevo = new NodoCircular<>(valor);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            cola.setSiguiente(cabeza);
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
            cola.setSiguiente(cabeza);
        }
        tamaño++;
    }

    public void agregarFinal(T valor) {
        NodoCircular<T> nuevo = new NodoCircular<>(valor);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            cola.setSiguiente(cabeza);
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
            cola.setSiguiente(cabeza);
        }
        tamaño++;
    }

    public void imprimirLista() {
        if (estaVacia()) {
            System.out.println("Lista vacía");
            return;
        }
        NodoCircular<T> actual = cabeza;
        do {
            System.out.print(actual.getValor() + " -> ");
            actual = actual.getSiguiente();
        } while (actual != cabeza);
        System.out.println("(cabeza)");
    }

    public boolean eliminar(T valor) {
        if (estaVacia()) return false;

        NodoCircular<T> actual = cabeza;
        NodoCircular<T> anterior = cola;
        do {
            if (actual.getValor().equals(valor)) {
                if (actual == cabeza) {
                    cabeza = cabeza.getSiguiente();
                    cola.setSiguiente(cabeza);
                } else if (actual == cola) {
                    cola = anterior;
                    cola.setSiguiente(cabeza);
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                tamaño--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return false;
    }

    public void borrarLista() {
        cabeza = null;
        cola = null;
        tamaño = 0;
    }

    // --- Iterator ---
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private NodoCircular<T> actual = cabeza;
            private boolean primeraVez = true;

            @Override
            public boolean hasNext() {
                return actual != null && (primeraVez || actual != cabeza);
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T valor = actual.getValor();
                actual = actual.getSiguiente();
                primeraVez = false;
                return valor;
            }
        };
    }

    public void invertirContenido() {
        if (cabeza == null || cabeza.getSiguiente() == cabeza) {
            return;
        }
        cola.setSiguiente(null); // romper circularidad
        cabeza = invertirRecursivo(cabeza, null);
        // restaurar circularidad
        NodoCircular<T> actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        cola = actual;
        cola.setSiguiente(cabeza);
    }

    private NodoCircular<T> invertirRecursivo(NodoCircular<T> actual, NodoCircular<T> anterior) {
        if (actual == null) {
            return anterior;
        }
        NodoCircular<T> siguiente = actual.getSiguiente();
        actual.setSiguiente(anterior);
        return invertirRecursivo(siguiente, actual);
    }

}

