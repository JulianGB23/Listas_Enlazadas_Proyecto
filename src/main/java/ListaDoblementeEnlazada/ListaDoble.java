package ListaDoblementeEnlazada;

import java.util.Iterator;

public class ListaDoble<T extends Comparable<T>> implements Iterable<T> {
    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;
    private int tamanio;

    public ListaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }


    public boolean estaVacia() {
        return cabeza == null;
    }


    public void agregarInicio(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }


    public void agregarFinal(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
        tamanio++;
    }


    public void agregar(int indice, T valor) {
        if (!indiceValido(indice)) throw new IndexOutOfBoundsException("Índice inválido");

        if (indice == 0) {
            agregarInicio(valor);
        } else if (indice == tamanio) {
            agregarFinal(valor);
        } else {
            NodoDoble<T> aux = obtenerNodo(indice);
            NodoDoble<T> nuevo = new NodoDoble<>(valor);

            nuevo.setAnterior(aux.getAnterior());
            nuevo.setSiguiente(aux);
            aux.getAnterior().setSiguiente(nuevo);
            aux.setAnterior(nuevo);

            tamanio++;
        }
    }

    public T obtenerValorNodo(int indice) {
        return obtenerNodo(indice).getValor();
    }


    public NodoDoble<T> obtenerNodo(int indice) {
        if (!indiceValido(indice)) throw new IndexOutOfBoundsException("Índice inválido");
        NodoDoble<T> aux;
        if (indice < tamanio / 2) {
            aux = cabeza;
            for (int i = 0; i < indice; i++) aux = aux.getSiguiente();
        } else {
            aux = cola;
            for (int i = tamanio - 1; i > indice; i--) aux = aux.getAnterior();
        }
        return aux;
    }


    public int obtenerPosicionNodo(T valor) {
        NodoDoble<T> aux = cabeza;
        int i = 0;
        while (aux != null) {
            if (aux.getValor().equals(valor)) return i;
            aux = aux.getSiguiente();
            i++;
        }
        return -1;
    }


    private boolean indiceValido(int indice) {
        return indice >= 0 && indice <= tamanio;
    }


    public void eliminarPrimero() {
        if (!estaVacia()) {
            if (cabeza == cola) {
                cabeza = cola = null;
            } else {
                cabeza = cabeza.getSiguiente();
                cabeza.setAnterior(null);
            }
            tamanio--;
        }
    }


    public void eliminarUltimo() {
        if (estaVacia()) return;
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }
        tamanio--;
    }


    public void eliminar(T valor) {
        NodoDoble<T> aux = cabeza;
        while (aux != null && !aux.getValor().equals(valor)) {
            aux = aux.getSiguiente();
        }
        if (aux == null) return;

        if (aux == cabeza) {
            eliminarPrimero();
        } else if (aux == cola) {
            eliminarUltimo();
        } else {
            aux.getAnterior().setSiguiente(aux.getSiguiente());
            aux.getSiguiente().setAnterior(aux.getAnterior());
            tamanio--;
        }
    }


    public void modificarNodo(int indice, T nuevoValor) {
        obtenerNodo(indice).setValor(nuevoValor);
    }


    public void ordenarLista() {
        if (tamanio <= 1) return;
        boolean cambiado;
        do {
            cambiado = false;
            NodoDoble<T> aux = cabeza;
            while (aux != null && aux.getSiguiente() != null) {
                if (aux.getValor().compareTo(aux.getSiguiente().getValor()) > 0) {
                    T temp = aux.getValor();
                    aux.setValor(aux.getSiguiente().getValor());
                    aux.getSiguiente().setValor(temp);
                    cambiado = true;
                }
                aux = aux.getSiguiente();
            }
        } while (cambiado);
    }


    public void imprimirLista() {
        NodoDoble<T> aux = cabeza;
        while (aux != null) {
            System.out.print(aux.getValor() + " <-> ");
            aux = aux.getSiguiente();
        }
        System.out.println("null");
    }


    public void imprimirListaReversa() {
        NodoDoble<T> aux = cola;
        while (aux != null) {
            System.out.print(aux.getValor() + " <-> ");
            aux = aux.getAnterior();
        }
        System.out.println("null");
    }


    public void borrarLista() {
        cabeza = cola = null;
        tamanio = 0;
    }


    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private NodoDoble<T> actual = cabeza;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                T valor = actual.getValor();
                actual = actual.getSiguiente();
                return valor;
            }
        };
    }

    public void invertirContenido() {
        if (cabeza == null || cabeza.getSiguiente() == cabeza) {
            return; // lista vacía o de un solo nodo
        }
        cabeza = invertirRecursivo(cabeza, null);
        cola = cabeza;
        while (cola.getSiguiente() != null && cola.getSiguiente() != cabeza) {
            cola = cola.getSiguiente();
        }
    }

    private NodoDoble<T> invertirRecursivo(NodoDoble<T> actual, NodoDoble<T> anterior) {
        if (actual == null) {
            return anterior;
        }
        NodoDoble<T> siguiente = actual.getSiguiente();
        actual.setSiguiente(anterior);
        actual.setAnterior(siguiente);
        return invertirRecursivo(siguiente, actual);
    }

}
