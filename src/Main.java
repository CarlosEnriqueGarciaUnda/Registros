import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Configurar el look and feel del sistema
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

                // Iniciar con la ventana de login
                JFrame frame = new JFrame("Login - Sistema TecNM");
                LogIn login = new LogIn();
                frame.setContentPane(login.getPanel_principal());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(400, 500);
                frame.setLocationRelativeTo(null); // Centrar en la pantalla
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                // Si hay error con el look and feel, mostrar igual
                JFrame frame = new JFrame("Login - Sistema TecNM");
                LogIn login = new LogIn();
                frame.setContentPane(login.getPanel_principal());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(400, 500);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}