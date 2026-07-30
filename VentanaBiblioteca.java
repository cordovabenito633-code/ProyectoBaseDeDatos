import javax.swing.*;

public class VentanaBiblioteca extends JFrame {

    public VentanaBiblioteca() {
        setTitle("Sistema de Biblioteca Universitaria");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        // 1. Instanciar los paneles una sola vez
        PanelLibros panelLibros = new PanelLibros();
        PanelUsuarios panelUsuarios = new PanelUsuarios();
        PanelPrestamos panelPrestamos = new PanelPrestamos();

        // 2. Agregar los paneles al JTabbedPane
        tabbedPane.addTab("Libros", panelLibros);
        tabbedPane.addTab("Usuarios", panelUsuarios);
        tabbedPane.addTab("Préstamos", panelPrestamos);

        // 3. (Opcional) Si quieres refrescar los datos al seleccionar una pestaña
        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            if (index == 2) { // Pestaña de Préstamos
                panelPrestamos.listarPrestamos(); // Esto actualizará la tabla y combos sin instanciar de nuevo
            }
        });

        add(tabbedPane);
    }
}
