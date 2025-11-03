import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AñadirContactos {
    private JPanel panel1;
    private JTextField CorreoJT;
    private JTextField PaisJT;
    private JTextField PlataformaJT;
    private JButton AñadirJB;
    private JLabel CorreoJL;
    private JLabel PaisJL;
    private JLabel PlataformaJL;

    private Contactos contactos;

    public AñadirContactos(Contactos contactos) {
        this.contactos = contactos;

        AñadirJB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String correo = CorreoJT.getText().trim();
                String pais = PaisJT.getText().trim();
                String plataforma = PlataformaJT.getText().trim();

                if (correo.isEmpty() || pais.isEmpty() || plataforma.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, rellena todos los campos antes de añadir el contacto.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                contactos.añadirContacto(correo, pais, plataforma);
                JOptionPane.showMessageDialog(null, "Contacto añadido correctamente");
                CorreoJT.setText("");
                PaisJT.setText("");
                PlataformaJT.setText("");
            }
        });
    }

    public JPanel getPanel() {
        return panel1;
    }
}


