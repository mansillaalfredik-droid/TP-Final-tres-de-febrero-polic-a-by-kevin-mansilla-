public class Main {
    public static void main(String[] args) {
        // 1. Crear 1 escuadrón
        Escuadron escuadron = new Escuadron("Halcón", "Comisaría 1ra - Caseros");

        // 2. Crear 4 policías
        Policia p1 = new Policia("Tyrion", "Lannister", 166338);
        Policia p2 = new Policia("María", "Gómez", 1002);
        Policia p3 = new Policia("Carlos", "Rodríguez", 1003);
        Policia p4 = new Policia("Laura", "Fernández", 1004);

        // Agregar policías al escuadrón
        escuadron.agregarPolicia(p1);
        escuadron.agregarPolicia(p2);
        escuadron.agregarPolicia(p3);
        escuadron.agregarPolicia(p4);

        // 3. Crear 2 armas cortas y 2 armas largas con distintos estados y calibres
        ArmaCorta corta1 = new ArmaCorta("Bersa Thunder", 9.0, 17, 50, EstadoArma.EN_USO, false);
        ArmaCorta corta2 = new ArmaCorta("Glock 18", 9.0, 19, 250, EstadoArma.EN_MANTENIMIENTO, true);

        ArmaLarga larga1 = new ArmaLarga("FN FAL", 7.62, 20, 600, EstadoArma.EN_USO, true, "Operativos tácticos de largo alcance", 4);
        ArmaLarga larga2 = new ArmaLarga("Remington 870", 12.0, 8, 100, EstadoArma.NUEVA, true, "Control de disturbios y brecheo", 2);

        // 4. Asignar armas a 3 policías y dejar 1 arma sin asignar (larga2 queda sin asignar)
        p1.asignarArma(corta1);
        p2.asignarArma(corta2);
        p3.asignarArma(larga1);

        // Agregar todas las armas al escuadrón
        escuadron.agregarArma(corta1);
        escuadron.agregarArma(corta2);
        escuadron.agregarArma(larga1);
        escuadron.agregarArma(larga2);

        // 5. Mostrar por consola lo solicitado
        System.out.println("1) Cantidad de integrantes del escuadrón: " + escuadron.cantidadIntegrantes());
        System.out.println();

        System.out.println("2) Listado de armas del escuadrón:");
        escuadron.listarArmas();
        System.out.println();

        System.out.println("3) Cantidad de armas en condiciones de ser usadas: " + escuadron.cantidadArmasEnCondiciones());
        System.out.println();

        System.out.println("4) Alcance de armas cortas (> 200m):");
        System.out.println("- " + corta1.getMarca() + ": " + (corta1.puedeDispararAMasDe200m() ? "Sí" : "No"));
        System.out.println("- " + corta2.getMarca() + ": " + (corta2.puedeDispararAMasDe200m() ? "Sí" : "No"));
        System.out.println();

        System.out.println("5) Comparación entre armas largas (" + larga1.getMarca() + " nivel " + larga1.getNivel() +
                           " vs " + larga2.getMarca() + " nivel " + larga2.getNivel() + "):");
        int comparacion = larga1.compareTo(larga2);
        if (comparacion > 0) {
            System.out.println("- " + larga1.getMarca() + " tiene mayor nivel que " + larga2.getMarca());
        } else if (comparacion < 0) {
            System.out.println("- " + larga1.getMarca() + " tiene menor nivel que " + larga2.getMarca());
        } else {
            System.out.println("- Ambas armas largas tienen el mismo nivel.");
        }
        System.out.println();

        // 6. Probar casos de error
        System.out.println("6) Pruebas de casos de error:");
        // Error A: Asignar un arma ya asignada a otro policía
        p4.asignarArma(corta1);

        // Error B: Crear un arma larga con nivel fuera de rango (nivel 7)
        try {
            ArmaLarga armaInvalida = new ArmaLarga("M4A1", 5.56, 30, 500, EstadoArma.NUEVA, true, "Asalto", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada correctamente al crear arma larga: " + e.getMessage());
        }
    }
}
