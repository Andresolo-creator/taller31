public class EjemploArbol {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        // Insertamos algunos valores
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("Recorrido InOrden del árbol:");
        arbol.recorrerInOrden(arbol.raiz);

        int x = 40;
        int mayores = arbol.contarMayoresQue(x);
        System.out.println("\nCantidad de valores mayores que " + x + ": " + mayores);
    }
}
