public class ArbolRojinegro<T extends Comparable<T>> {
    private Nodo<T> raiz;
    private int elementos;

    //////////////////// AGREGAR ////////////////////
    public void agregar(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        this.raiz = agregar(this.raiz, nuevo);
        this.recolorear(nuevo);
    }

    private Nodo<T> agregar(Nodo<T> actual, Nodo<T> nuevo) {
        if (actual == null) {
            this.elementos++;
            return nuevo;
        }

        if (nuevo.getElemento().compareTo(actual.getElemento()) < 0) {
            actual.setIzquierdo(agregar(actual.getIzquierdo(), nuevo));
            actual.getIzquierdo().setPadre(actual); // Agregamos está línea para ir actualizando el padre.
        } else if (nuevo.getElemento().compareTo(actual.getElemento()) > 0) {
            actual.setDerecho(agregar(actual.getDerecho(), nuevo));
            actual.getDerecho().setPadre(actual); // Agregamos está línea para ir actualizando el padre.
        }
        // Si es igual, no lo insertamos (evitamos duplicados)
        return actual;
    }

    //////////////////// ELIMINAR ////////////////////
    public void eliminar(T elemento) {
        Nodo<T> nodoAEliminar = buscarNodo(raiz, elemento);
        if (nodoAEliminar == null) {
            return;
        }

        Nodo<T> y = nodoAEliminar;
        boolean yColor = y.getColor();
        Nodo<T> x;

        if (nodoAEliminar.getIzquierdo() == null) {
            x = nodoAEliminar.getDerecho();
            sustituirNodo(nodoAEliminar, nodoAEliminar.getDerecho());
        } else if (nodoAEliminar.getDerecho() == null) {
            x = nodoAEliminar.getIzquierdo();
            sustituirNodo(nodoAEliminar, nodoAEliminar.getIzquierdo());
        } else {
            y = encontrarMinimo(nodoAEliminar.getDerecho());
            yColor = y.getColor();
            x = y.getDerecho();

            sustituirNodo(y, x);
            y.setDerecho(nodoAEliminar.getDerecho());
            y.getDerecho().setPadre(y);

            sustituirNodo(nodoAEliminar, y);
            y.setIzquierdo(nodoAEliminar.getIzquierdo());
            y.getIzquierdo().setPadre(y);
            y.setColor(nodoAEliminar.getColor());
        }

        if (!yColor) {
            recolorearEliminacion(x, y.getPadre());
        }
    }

    //////////////////// MÉTODOS AUXILIARES ////////////////////
    private void recolorear(Nodo<T> z) {
        while (z.getPadre() != null && z.getPadre().getColor()) {
            if (z.getPadre().equals(z.getPadre().getPadre().getIzquierdo())) {
                Nodo<T> tio = z.getPadre().getPadre().getDerecho();

                // Caso 1: el tío es rojo
                if (tio != null && tio.getColor()) {
                    z.getPadre().setColor(false);
                    tio.setColor(false);
                    z.getPadre().getPadre().setColor(true);
                    z = z.getPadre().getPadre();
                } else {
                    // Caso 2: z es hijo derecho y rotación izquierda
                    if (z.equals(z.getPadre().getDerecho())) {
                        z = z.getPadre();
                        rotacionIzquierda(z);
                    }
                    // Caso 3: z es hijo izquierdo y rotación derecha
                    z.getPadre().setColor(false);
                    z.getPadre().getPadre().setColor(true);
                    rotacionDerecha(z.getPadre().getPadre());
                }
            } else {
                // Casos simétricos: padre de z es hijo derecho del abuelo
                Nodo<T> tio = z.getPadre().getPadre().getIzquierdo();

                if (tio != null && tio.getColor()) {
                    z.getPadre().setColor(false);
                    tio.setColor(false);
                    z.getPadre().getPadre().setColor(true);
                    z = z.getPadre().getPadre();
                } else {
                    if (z.equals(z.getPadre().getIzquierdo())) {
                        z = z.getPadre();
                        rotacionDerecha(z);
                    }
                    z.getPadre().setColor(false);
                    z.getPadre().getPadre().setColor(true);
                    rotacionIzquierda(z.getPadre().getPadre());
                }
            }
        }
        raiz.setColor(false); // la raíz siempre la coloreamos de negra.
    }

    private void rotacionIzquierda(Nodo<T> x) {
        Nodo<T> y = x.getDerecho();
        x.setDerecho(y.getIzquierdo());

        if (y.getIzquierdo() != null) {
            y.getIzquierdo().setPadre(x);
        }

        y.setPadre(x.getPadre());
        if (x.getPadre() == null) {
            this.raiz = y;
        } else if (x.equals(x.getPadre().getIzquierdo())) {
            x.getPadre().setIzquierdo(y);
        } else {
            x.getPadre().setDerecho(y);
        }
        y.setIzquierdo(x);
        x.setPadre(y);
    }

    private void rotacionDerecha(Nodo<T> x) {
        Nodo<T> y = x.getIzquierdo();
        x.setIzquierdo(y.getDerecho());

        if (y.getDerecho() != null) {
            y.getDerecho().setPadre(x);
        }

        y.setPadre(x.getPadre());
        if (x.getPadre() == null) {
            this.raiz = y;
        } else if (x.equals(x.getPadre().getIzquierdo())) {
            x.getPadre().setIzquierdo(y);
        } else {
            x.getPadre().setDerecho(y);
        }

        y.setDerecho(x);
        x.setPadre(y);
    }

    private void recolorearEliminacion(Nodo<T> x, Nodo<T> padre) {
        System.out.println("raiz = " + this.raiz + "x = " + x + ", padre = " + padre);
        while ((x != raiz) && (x == null || !x.getColor())) {
            if (x == padre.getIzquierdo()) {
                Nodo<T> w = padre.getDerecho();
                if (w != null && w.getColor()) {
                    w.setColor(false);
                    padre.setColor(true);
                    rotacionIzquierda(padre);
                    w = padre.getDerecho();
                }
                if ((w.getIzquierdo() == null || !w.getIzquierdo().getColor()) &&
                        (w.getDerecho() == null || !w.getDerecho().getColor())) {
                    w.setColor(true);
                    x = padre;
                    padre = x.getPadre();
                } else {
                    if (w.getDerecho() == null || !w.getDerecho().getColor()) {
                        if (w.getIzquierdo() != null)
                            w.getIzquierdo().setColor(false);
                        w.setColor(true);
                        rotacionDerecha(w);
                        w = padre.getDerecho();
                    }
                    w.setColor(padre.getColor());
                    padre.setColor(false);
                    if (w.getDerecho() != null)
                        w.getDerecho().setColor(false);
                    rotacionIzquierda(padre);
                    break;
                }
            } else {
                Nodo<T> w = padre.getIzquierdo();
                if (w != null && w.getColor()) {
                    w.setColor(false);
                    padre.setColor(true);
                    rotacionDerecha(padre);
                    w = padre.getIzquierdo();
                }
                if ((w.getDerecho() == null || !w.getDerecho().getColor()) &&
                        (w.getIzquierdo() == null || !w.getIzquierdo().getColor())) {
                    w.setColor(true);
                    x = padre;
                    padre = x.getPadre();
                } else {
                    if (w.getIzquierdo() == null || !w.getIzquierdo().getColor()) {
                        if (w.getDerecho() != null)
                            w.getDerecho().setColor(false);
                        w.setColor(true);
                        rotacionIzquierda(w);
                        w = padre.getIzquierdo();
                    }
                    w.setColor(padre.getColor());
                    padre.setColor(false);
                    if (w.getIzquierdo() != null)
                        w.getIzquierdo().setColor(false);
                    rotacionDerecha(padre);
                    break;
                }
            }
        }
        if (x != null) {
            x.setColor(false);
        }
    }

    private Nodo<T> encontrarMinimo(Nodo<T> nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }

    // Este método sustituye a x por y.
    private void sustituirNodo(Nodo<T> x, Nodo<T> y) {
        if (x.getPadre() == null) { // Se verifica si x es la raiz.
            raiz = y; // y pasa a ser la raíz.
        } else if (x.equals(x.getPadre().getIzquierdo())) { // Se verifica si x es hijo izquierdo.
            x.getPadre().setIzquierdo(y); // y ahora es hijo izquierdo del padre de x.
        } else {
            x.getPadre().setDerecho(y); // y ahora es hijo derecho del padre de x.
        }
        // Ya actualizamos las referencias que representan los hijo del padre de x.
        // Ahora solo falta actualizar la referencia del padre de y.
        if (y != null) {
            y.setPadre(x.getPadre()); // el padre de x se convierte ahora en papá de y.
        }
    }

    private void construirArbol(Nodo<T> nodo, StringBuilder sb, String prefijo, boolean esDerecho) {
        if (nodo != null) {
            sb.append(prefijo);
            sb.append(esDerecho ? "├── " : "└── ");
            sb.append(nodo.getElemento())
                    .append(nodo.getColor() ? "(R)" : "(N)")
                    .append("\n");

            construirArbol(nodo.getIzquierdo(), sb, prefijo + (esDerecho ? "│   " : "    "), true);
            construirArbol(nodo.getDerecho(), sb, prefijo + (esDerecho ? "│   " : "    "), false);
        }
    }

    private Nodo<T> buscarNodo(Nodo<T> actual, T elemento) {
        if (actual == null) {
            return null; // no encontrado
        }

        int cmp = elemento.compareTo(actual.getElemento());

        if (cmp == 0) {
            return actual; // encontrado
        } else if (cmp < 0) {
            return buscarNodo(actual.getIzquierdo(), elemento);
        } else {
            return buscarNodo(actual.getDerecho(), elemento);
        }
    }

    public boolean esRojinegro() {
        return true;
    }

    //////////////////// MÉTODO TO STRING ////////////////////
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        construirArbol(raiz, sb, "", false);
        return sb.toString();
    }
}
