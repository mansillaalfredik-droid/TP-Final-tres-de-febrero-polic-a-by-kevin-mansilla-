public class Policia {
    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    /**
     * Asigna un arma al policía actualizando ambos lados de la relación.
     * Si el policía ya tiene un arma o el arma ya pertenece a otro policía,
     * se rechaza la operación para mantener la integridad de los datos.
     */
    public void asignarArma(Arma arma) {
        if (arma == null) {
            System.out.println("Error: No se puede asignar un arma nula.");
            return;
        }
        if (this.arma != null) {
            System.out.println("Error: El policía " + nombre + " " + apellido + " ya tiene un arma asignada.");
            return;
        }
        if (arma.getPolicia() != null) {
            System.out.println("Error: El arma " + arma.getMarca() + " ya está asignada a otro policía.");
            return;
        }

        this.arma = arma;
        arma.setPolicia(this);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    public void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }

    public Arma getArma() {
        return arma;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (Legajo: " + legajo + ")";
    }
}
