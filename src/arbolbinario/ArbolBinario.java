public class ArbolBinario {
    Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    // Insertar un valor en el árbol
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }
        if (valor < actual.valor) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        return actual;
    }

    // Método para contar cuántos valores son mayores que X
    public int contarMayoresQue(int x) {
        return contarRecursivo(raiz, x);
    }

    private int contarRecursivo(Nodo actual, int x) {
        if (actual == null) {
            return 0;
        }
        if (actual.valor > x) {
            // Cuenta este nodo y sigue buscando en ambos lados
            return 1 + contarRecursivo(actual.izquierdo, x) + contarRecursivo(actual.derecho, x);
        } else {
            // Si no es mayor, solo busca en el lado derecho
            return contarRecursivo(actual.derecho, x);
        }
    }

    // Recorrido InOrden para mostrar el árbol ordenado
    public void recorrerInOrden(Nodo nodo) {
        if (nodo != null) {
            recorrerInOrden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            recorrerInOrden(nodo.derecho);
        }
    }
}
