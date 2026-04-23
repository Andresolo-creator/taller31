package arbolbinario;
public class ArbolGenealogico {
    Persona raiz;

    public ArbolGenealogico(String nombreRaiz) {
        raiz = new Persona(nombreRaiz);
    }

    // Agregar hijos a una persona
    public void agregarHijos(Persona padre, String nombreIzq, String nombreDer) {
        if (nombreIzq != null) {
            padre.hijoIzquierdo = new Persona(nombreIzq);
        }
        if (nombreDer != null) {
            padre.hijoDerecho = new Persona(nombreDer);
        }
    }

    // Recorrido en preorden para simular invitaciones a la reunión
    public void invitarFamilia(Persona persona) {
        if (persona != null) {
            System.out.println("Invitando a: " + persona.nombre);
            invitarFamilia(persona.hijoIzquierdo);
            invitarFamilia(persona.hijoDerecho);
        }
    }

    // Buscar si una persona está en el árbol
    public boolean buscarPersona(Persona persona, String nombre) {
        if (persona == null) return false;
        if (persona.nombre.equals(nombre)) return true;
        return buscarPersona(persona.hijoIzquierdo, nombre) || buscarPersona(persona.hijoDerecho, nombre);
    }
}
