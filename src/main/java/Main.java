import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Contactos contactos = new Contactos();
        AñadirContactos añadir = new AñadirContactos(contactos);

        JFrame frame = new JFrame("Gestión de Contactos");
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.add(añadir.getPanel());
        mainPanel.add(contactos.getPanel());

        frame.setContentPane(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setVisible(true);
    }
}
