package ListaCircularDoblemente;


public class NodoDobleCircular<T> {
    private T valor;
    private NodoDobleCircular<T> siguiente;
    private NodoDobleCircular<T> anterior;

    public NodoDobleCircular(T valor) {
        this.valor = valor;
        this.siguiente = null;
        this.anterior = null;
    }

    public T getValor() { return valor; }
    public void setValor(T valor) { this.valor = valor; }

    public NodoDobleCircular<T> getSiguiente() { return siguiente; }
    public void setSiguiente(NodoDobleCircular<T> siguiente) { this.siguiente = siguiente; }

    public NodoDobleCircular<T> getAnterior() { return anterior; }
    public void setAnterior(NodoDobleCircular<T> anterior) { this.anterior = anterior; }
}

