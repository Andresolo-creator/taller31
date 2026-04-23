package arbolbinario;
public class ReunionFamiliar {
    public static void main(String[] args) {
        // Creamos el árbol genealógico con el abuelo como raíz
        ArbolGenealogico familia = new ArbolGenealogico("Abuelo Juan");

        // Agregamos hijos al abuelo
        familia.agregarHijos(familia.raiz, "Hijo Pedro", "Hija María");

        // Agregamos nietos
        familia.agregarHijos(familia.raiz.hijoIzquierdo, "Nieto Luis", "Nieto Ana");
        familia.agregarHijos(familia.raiz.hijoDerecho, "Nieto Carlos", "Nieto Sofía");

        // Simulamos enviar invitaciones a todos los miembros
        System.out.println("Lista de invitados a la reunión familiar:");
        familia.invitarFamilia(familia.raiz);

        // Verificamos si alguien está invitado
        String nombreBuscado = "Nieto Ana";
        boolean estaInvitado = familia.buscarPersona(familia.raiz, nombreBuscado);
        System.out.println("\n¿Está " + nombreBuscado + " invitada? " + (estaInvitado ? "Sí" : "No"));
    }
}
