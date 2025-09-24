package ListaCircularDoblemente;


import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaCircularDoble<T extends Comparable<T>> implements Iterable<T> {
    private NodoDobleCircular<T> cabeza;
    private NodoDobleCircular<T> cola;
    private int tamanio;

    public ListaCircularDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }


    public void agregarInicio(T valor) {
        NodoDobleCircular<T> nuevo = new NodoDobleCircular<>(valor);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            cabeza.setSiguiente(cabeza);
            cabeza.setAnterior(cabeza);
        } else {
            nuevo.setSiguiente(cabeza);
            nuevo.setAnterior(cola);
            cabeza.setAnterior(nuevo);
            cola.setSiguiente(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    public void agregarFinal(T valor) {
        NodoDobleCircular<T> nuevo = new NodoDobleCircular<>(valor);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            cabeza.setSiguiente(cabeza);
            cabeza.setAnterior(cabeza);
        } else {
            nuevo.setAnterior(cola);
            nuevo.setSiguiente(cabeza);
            cola.setSiguiente(nuevo);
            cabeza.setAnterior(nuevo);
            cola = nuevo;
        }
        tamanio++;
    }

    public boolean eliminar(T valor) {
        if (estaVacia()) return false;

        NodoDobleCircular<T> actual = cabeza;
        do {
            if (actual.getValor().equals(valor)) {
                if (actual == cabeza && actual == cola) {
                    cabeza = null;
                    cola = null;
                } else if (actual == cabeza) {
                    cabeza = cabeza.getSiguiente();
                    cabeza.setAnterior(cola);
                    cola.setSiguiente(cabeza);
                } else if (actual == cola) {
                    cola = cola.getAnterior();
                    cola.setSiguiente(cabeza);
                    cabeza.setAnterior(cola);
                } else {
                    actual.getAnterior().setSiguiente(actual.getSiguiente());
                    actual.getSiguiente().setAnterior(actual.getAnterior());
                }
                tamanio--;
                return true;
            }
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return false;
    }

    public void borrarLista() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public void imprimirLista() {
        if (estaVacia()) {
            System.out.println("Lista vacía");
            return;
        }
        NodoDobleCircular<T> actual = cabeza;
        do {
            System.out.print(actual.getValor() + " <-> ");
            actual = actual.getSiguiente();
        } while (actual != cabeza);
        System.out.println("(cabeza)");
    }

    public void imprimirListaReversa() {
        if (estaVacia()) {
            System.out.println("Lista vacía");
            return;
        }
        NodoDobleCircular<T> actual = cola;
        do {
            System.out.print(actual.getValor() + " <-> ");
            actual = actual.getAnterior();
        } while (actual != cola);
        System.out.println("(cola)");
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private NodoDobleCircular<T> actual = cabeza;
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
        cola.setSiguiente(null);
        cabeza.setAnterior(null);

        cabeza = invertirRecursivo(cabeza, null);

        NodoDobleCircular<T> actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        cola = actual;
        cola.setSiguiente(cabeza);
        cabeza.setAnterior(cola);
    }

    private NodoDobleCircular<T> invertirRecursivo(NodoDobleCircular<T> actual, NodoDobleCircular<T> anterior) {
        if (actual == null) {
            return anterior;
        }
        NodoDobleCircular<T> siguiente = actual.getSiguiente();
        actual.setSiguiente(anterior);
        actual.setAnterior(siguiente);
        return invertirRecursivo(siguiente, actual);
    }

}
