import javax.swing.*;

public class VentanaTienda {
    private JPanel panelPrincipal;
    private JTextField txtId, txtBusqNom, txtPrecio, txtMes, txtCant;    private JButton btnBusqId, btnBusqNom, btnActPrecio, btnVenta;
    private JTextArea txtResultados;

    private GestorTienda gestor = new GestorTienda();

    public VentanaTienda() {
        // Evento Buscar por ID
        btnBusqId.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                Producto p = gestor.buscarPorId(id);
                if (p != null) txtResultados.setText("Encontrado:\n" + p.toString());
                else txtResultados.setText("ID no encontrado.");
            } catch (Exception ex) { txtResultados.setText("Error: ID inválido."); }
        });

        // Evento Buscar por Nombre
        btnBusqNom.addActionListener(e -> {
            String nom = txtBusqNom.getText(); // <-- Aquí cambiamos a txtBusqNom
            Producto p = gestor.buscarPorNombre(nom);
            if (p != null) txtResultados.setText("Encontrado:\n" + p.toString());
            else txtResultados.setText("Nombre no encontrado.");
        });

        // Evento Actualizar Precio
        btnActPrecio.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                double precio = Double.parseDouble(txtPrecio.getText());
                if (gestor.actualizarPrecio(id, precio)) {
                    txtResultados.setText("Precio actualizado!\n" + gestor.buscarPorId(id).toString());
                } else txtResultados.setText("Error: No se encontró el ID.");
            } catch (Exception ex) { txtResultados.setText("Error: Datos numéricos inválidos."); }
        });

        // Evento Registrar Venta
        btnVenta.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                int mes = Integer.parseInt(txtMes.getText());
                int cant = Integer.parseInt(txtCant.getText());
                if (gestor.registrarVenta(id, mes, cant)) {
                    txtResultados.setText("Venta registrada!\n" + gestor.buscarPorId(id).toString());
                } else txtResultados.setText("Error: Verifique ID y Mes (1-3).");
            } catch (Exception ex) { txtResultados.setText("Error: Datos de venta inválidos."); }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tienda en Linea - Gestion");
        frame.setContentPane(new VentanaTienda().panelPrincipal); // Vincula el panel del form
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}