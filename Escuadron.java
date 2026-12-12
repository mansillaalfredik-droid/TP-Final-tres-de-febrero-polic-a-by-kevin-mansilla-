import java.util.ArrayList;

public class Escuadron {
    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<>();
        this.armas = new ArrayList<>();
    }

    /**
     * Incorpora un policía al escuadrón actualizando ambos lados de la relación.
     * Rechaza la incorporación si el policía ya pertenece a un escuadrón.
     */
    public void agregarPolicia(Policia p) {
        if (p == null) {
            System.out.println("Error: No se puede agregar un policía nulo.");
            return;
        }
        if (p.getEscuadron() != null) {
            System.out.println("Error: El policía " + p.getNombre() + " " + p.getApellido() +
                               " ya pertenece al escuadrón " + p.getEscuadron().getNombre() + ".");
            return;
        }
        if (!policias.contains(p)) {
            policias.add(p);
            p.setEscuadron(this);
        }
    }

    /**
     * Incorpora un arma al inventario del escuadrón evitando duplicados.
     */
    public void agregarArma(Arma a) {
        if (a == null) {
            System.out.println("Error: No se puede agregar un arma nula.");
            return;
        }
        if (armas.contains(a)) {
            System.out.println("Error: El arma " + a.getMarca() + " ya se encuentra registrada en este escuadrón.");
            return;
        }
        armas.add(a);
    }

    public int cantidadIntegrantes() {
        return policias.size();
    }

    public void listarArmas() {
        System.out.println("=== Listado de Armas - Escuadrón " + nombre + " (" + comisaria + ") ===");
        if (armas.isEmpty()) {
            System.out.println("No hay armas registradas en este escuadrón.");
            return;
        }
        for (Arma arma : armas) {
            System.out.println("- " + arma);
        }
    }

    public int cantidadArmasEnCondiciones() {
        int contador = 0;
        for (Arma arma : armas) {
            if (arma.estaEnCondiciones()) {
                contador++;
            }
        }
        return contador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComisaria() {
        return comisaria;
    }

    public void setComisaria(String comisaria) {
        this.comisaria = comisaria;
    }

    public ArrayList<Policia> getPolicias() {
        return policias;
    }

    public ArrayList<Arma> getArmas() {
        return armas;
    }

    @Override
    public String toString() {
        return "Escuadrón " + nombre + " - Comisaría: " + comisaria +
               " | Integrantes: " + cantidadIntegrantes() +
               " | Armas totales: " + armas.size();
    }
}
