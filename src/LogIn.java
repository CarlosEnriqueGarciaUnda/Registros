import javax.swing.*;
import java.awt.*;

public class LogIn {
    private JPanel panelPrincipal;
    private JTextField emailTextField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LogIn() {
        crearInterfaz();

        loginButton.addActionListener(e -> {
            String usuario = emailTextField.getText();
            String password = new String(passwordField.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "Por favor ingrese usuario y contraseña",
                        "Error de Login",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Cerrar ventana de login
            JFrame loginFrame = (JFrame) SwingUtilities.getWindowAncestor(panelPrincipal);
            loginFrame.dispose();

            // Abrir ventana principal
            abrirPanelPrincipal();
        });
    }

    private void crearInterfaz() {
        // Panel principal
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(400, 500));

        // Panel con fondo azul
        JPanel panelAzul = new JPanel(new BorderLayout());
        panelAzul.setBackground(new Color(70, 130, 180)); // Azul
        panelAzul.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel del formulario (blanco)
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;

        // Título
        JLabel titulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(titulo, gbc);

        // Icono
        JLabel icono = new JLabel("🎓 TecNM", SwingConstants.CENTER);
        icono.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 1;
        panelFormulario.add(icono, gbc);

        // Subtítulo
        JLabel subtitulo = new JLabel("Please sign in", SwingConstants.CENTER);
        gbc.gridy = 2;
        panelFormulario.add(subtitulo, gbc);

        // Campo email
        emailTextField = new JTextField("Email address");
        emailTextField.setPreferredSize(new Dimension(200, 30));
        gbc.gridy = 3;
        panelFormulario.add(emailTextField, gbc);

        // Campo contraseña
        passwordField = new JPasswordField("Password");
        passwordField.setPreferredSize(new Dimension(200, 30));
        gbc.gridy = 4;
        panelFormulario.add(passwordField, gbc);

        // Checkbox
        JCheckBox rememberCheckbox = new JCheckBox("Remember me");
        gbc.gridy = 5;
        panelFormulario.add(rememberCheckbox, gbc);

        // Botón login
        loginButton = new JButton("Sign in");
        loginButton.setPreferredSize(new Dimension(200, 35));
        gbc.gridy = 6;
        panelFormulario.add(loginButton, gbc);

        // Copyright
        JLabel copyright = new JLabel("© 2017–2025", SwingConstants.CENTER);
        gbc.gridy = 7;
        panelFormulario.add(copyright, gbc);

        // Limpiar placeholders al hacer clic
        emailTextField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (emailTextField.getText().equals("Email address")) {
                    emailTextField.setText("");
                }
            }
        });

        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (new String(passwordField.getPassword()).equals("Password")) {
                    passwordField.setText("");
                }
            }
        });

        // Ensamblar
        panelAzul.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelAzul, BorderLayout.CENTER);
    }

    private void abrirPanelPrincipal() {
        JFrame mainFrame = new JFrame("Sistema Principal - TecNM");
        Panel_Principal principal = new Panel_Principal();
        mainFrame.setContentPane(principal.getPanelPrincipal());
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1200, 700);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }
}