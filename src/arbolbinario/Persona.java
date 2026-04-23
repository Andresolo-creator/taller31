package arbolbinario;
public class Persona {
    String nombre;
    Persona hijoIzquierdo; // primer hijo
    Persona hijoDerecho;   // segundo hijo

    public Persona(String nombre) {
        this.nombre = nombre;
        hijoIzquierdo = hijoDerecho = null;
    }
}
