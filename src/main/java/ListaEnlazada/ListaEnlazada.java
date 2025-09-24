package ListaEnlazada;


import java.util.Iterator;

public class ListaEnlazada<T extends Comparable<T>> implements Iterable<T> {
    private Nodo<T> cabeza;
    private int tamanio;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamanio = 0;
    }


    public boolean estaVacia() {

        return cabeza == null;
    }


    public void agregarInicio(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        tamanio++;
    }


    public void agregarFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo<T> aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        tamanio++;
    }


    public void agregar(int indice, T valor) {
        if (!indiceValido(indice)) throw new IndexOutOfBoundsException("Índice inválido");

        if (indice == 0) {
            agregarInicio(valor);
        } else {
            Nodo<T> nuevo = new Nodo<>(valor);
            Nodo<T> aux = cabeza;
            for (int i = 0; i < indice - 1; i++) {
                aux = aux.getSiguiente();
            }
            nuevo.setSiguiente(aux.getSiguiente());
            aux.setSiguiente(nuevo);
            tamanio++;
        }
    }


    public T obtenerValorNodo(int indice) {

        return obtenerNodo(indice).getValor();
    }


    public Nodo<T> obtenerNodo(int indice) {
        if (!indiceValido(indice)) throw new IndexOutOfBoundsException("Índice inválido");
        Nodo<T> aux = cabeza;
        for (int i = 0; i < indice; i++) {
            aux = aux.getSiguiente();
        }
        return aux;
    }

    public int obtenerPosicionNodo(T valor) {
        Nodo<T> aux = cabeza;
        int i = 0;
        while (aux != null) {
            if (aux.getValor().equals(valor)) {
                return i;
            }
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
            cabeza = cabeza.getSiguiente();
            tamanio--;
        }
    }


    public void eliminarUltimo() {
        if (estaVacia()) return;
        if (cabeza.getSiguiente() == null) {
            cabeza = null;
        } else {
            Nodo<T> aux = cabeza;
            while (aux.getSiguiente().getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(null);
        }
        tamanio--;
    }


    public void eliminar(T valor) {
        if (estaVacia()) return;
        if (cabeza.getValor().equals(valor)) {
            eliminarPrimero();
            return;
        }
        Nodo<T> aux = cabeza;
        while (aux.getSiguiente() != null && !aux.getSiguiente().getValor().equals(valor)) {
            aux = aux.getSiguiente();
        }
        if (aux.getSiguiente() != null) {
            aux.setSiguiente(aux.getSiguiente().getSiguiente());
            tamanio--;
        }
    }


    public void modificarNodo(int indice, T nuevoValor) {
        Nodo<T> nodo = obtenerNodo(indice);
        nodo.setValor(nuevoValor);
    }


    public void ordenarLista() {
        if (tamanio <= 1) return;
        boolean cambiado;
        do {
            cambiado = false;
            Nodo<T> aux = cabeza;
            while (aux.getSiguiente() != null) {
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
        Nodo<T> aux = cabeza;
        while (aux != null) {
            System.out.print(aux.getValor() + " -> ");
            aux = aux.getSiguiente();
        }
        System.out.println("null");
    }


    public void borrarLista() {
        cabeza = null;
        tamanio = 0;
    }


    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;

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
        if (cabeza == null || cabeza.getSiguiente() == null) {
            return;
        }
        cabeza = invertirRecursivo(cabeza, null);
    }

    private Nodo<T> invertirRecursivo(Nodo<T> actual, Nodo<T> anterior) {
        if (actual == null) {
            return anterior;
        }
        Nodo<T> siguiente = actual.getSiguiente();
        actual.setSiguiente(anterior);
        return invertirRecursivo(siguiente, actual);
    }
}

