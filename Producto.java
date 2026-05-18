public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int[] ventasMensuales; // Arreglo de tamaño 3 (Mes 1, Mes 2, Mes 3)

    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.ventasMensuales = new int[3]; // Inician en 0
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int[] getVentasMensuales() { return ventasMensuales; }

    public void registrarVenta(int mes, int cantidad) {
        if (mes >= 1 && mes <= 3) {
            this.ventasMensuales[mes - 1] += cantidad;
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio +
                "\nVENTAS -> Mes 1: " + ventasMensuales[0] + " | Mes 2: " + ventasMensuales[1] + " | Mes 3: " + ventasMensuales[2] +
                "\n---------------------------------------------------------";
    }
}