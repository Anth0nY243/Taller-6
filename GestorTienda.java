public class GestorTienda {
    private Producto[] catalogo;

    public GestorTienda() {
        catalogo = new Producto[]{
                new Producto(101, "Laptop Pro", 1200.0),
                new Producto(205, "Monitor 4K", 350.0),
                new Producto(310, "Teclado Mecanico", 85.0)
        };
    }

    // ALGORITMO: Búsqueda Binaria por ID
    public Producto buscarPorId(int idBuscado) {
        int inicio = 0, fin = catalogo.length - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            if (catalogo[medio].getId() == idBuscado) return catalogo[medio];
            if (catalogo[medio].getId() < idBuscado) inicio = medio + 1;
            else fin = medio - 1;
        }
        return null;
    }

    // ALGORITMO: Búsqueda por Nombre (Subcadena)
    public Producto buscarPorNombre(String sub) {
        for (Producto p : catalogo) {
            if (p.getNombre().toLowerCase().contains(sub.toLowerCase())) return p;
        }
        return null;
    }

    public boolean actualizarPrecio(int id, double nuevoP) {
        Producto p = buscarPorId(id);
        if (p != null) { p.setPrecio(nuevoP); return true; }
        return false;
    }

    public boolean registrarVenta(int id, int mes, int cant) {
        Producto p = buscarPorId(id);
        if (p != null) { p.registrarVenta(mes, cant); return true; }
        return false;
    }
}