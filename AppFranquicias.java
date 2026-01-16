public class AppFranquicias {
    public static void main(String[] args) {
        Franquicia f1 = new Franquicia();
        f1.nombre = "Farmacias Salud";
        f1.dueño = "Juan";
        f1.tipo = "Farmacia";
        f1.ciudad = "Querétaro";
        f1.sucursales = 12;

        Franquicia f2 = new Franquicia();
        f2.nombre = "Oxxo";
        f2.dueño = "Carlos";
        f2.tipo = "Autoservicio";
        f2.ciudad = "Querétaro";
        f2.sucursales = 582;

        Franquicia f3 = new Franquicia();
        f3.nombre = "Popeyes";
        f3.dueño = "Miguel";
        f3.tipo = "Pollo frito";
        f3.ciudad = "Querétaro";
        f3.sucursales = 2;

        f1.mostrarInfo();
        f2.mostrarInfo();
        f3.mostrarInfo();
    }
}

// Creación de la Clase
class Franquicia {
    // Atributos
    String nombre;
    String dueño;
    String tipo;
    String ciudad;
    int sucursales;

    // Métodos
    public void mostrarInfo() {
        System.out.println("Franquicia: " + nombre);
        System.out.println("Dueño: " + dueño);
        System.out.println("Tipo: " + tipo);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Sucursales: " + sucursales);
        System.out.println("------------------------");
    }
}