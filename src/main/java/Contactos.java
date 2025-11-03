import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Contactos {
    private JPanel JPanel1;
    private JPanel panel1;
    private JTable tablacontactos;
    private JTable tablaContactos;
    private JScrollPane scrollPane;

    private DefaultTableModel modelo;

    public Contactos() {
        modelo = new DefaultTableModel(new String[]{"Correo", "País", "Plataforma"}, 0);
        tablacontactos.setModel(modelo);
    }

    public JPanel getPanel() {
        return JPanel1;
    }

    public void añadirContacto(String correo, String pais, String plataforma) {
        modelo.addRow(new Object[]{correo, pais, plataforma});
    }
}
