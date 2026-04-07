public class Nodo<T> {

    private T elemento;
    private Nodo<T> padre;
    private Nodo<T> izquierdo;
    private Nodo<T> derecho;
    private boolean color; // true = ROJO, false = NEGRO

    public Nodo(T elemento) {
        this.elemento = elemento;
        // Las siguientes 3 líneas recuerden que no son necesarias ya que cualquier
        // objeto se inicializa por defecto con null;
        this.izquierdo = null;
        this.derecho = null;
        this.padre = null;
        this.color = true; // Recuerden que cualquier nodo nuevo es de color rojo.
    }

    public T getElemento() {
        return elemento;
    }

    public void setElemento(T elemento) {
        this.elemento = elemento;
    }

    public Nodo<T> getPadre() {
        return padre;
    }

    public void setPadre(Nodo<T> padre) {
        this.padre = padre;
    }

    public Nodo<T> getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(Nodo<T> izquierdo) {
        this.izquierdo = izquierdo;
    }

    public Nodo<T> getDerecho() {
        return derecho;
    }

    public void setDerecho(Nodo<T> derecho) {
        this.derecho = derecho;
    }

    public boolean getColor() {
        return color;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object objeto) {
        /**
         * Si el objeto que manda a llamar el método equals se compara consigo mismo.
         */
        if (this == objeto) {
            return true;
        }

        /**
         * Si objeto es un ejemplar de la clase Nodo, se crea un ejemplar
         * temporal llamado otroNodo y no se ejecuta lo que está dentro del
         * if.
         */
        if (!(objeto instanceof Nodo otroNodo)) {
            return false;
        }

        /**
         * Si pasó la validación anterior solamente nos falta comparar si el
         * elemento del nodo que mandó a llamar al método es igual al elemento
         * del nodo temporal creado anteriormente.
         */
        return this.elemento.equals(otroNodo.elemento);
    }

    public String toString() {
        return "| " + this.elemento + " | ";
    }
}