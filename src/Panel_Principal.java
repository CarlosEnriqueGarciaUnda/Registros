import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class Panel_Principal {
    private JPanel panelPrincipal;

    public Panel_Principal() {
        crearInterfaz();
    }

    private void crearInterfaz() {
        // Panel principal con BorderLayout
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // Crear menú lateral
        JPanel menu = crearMenu();

        // Crear panel central con CardLayout
        JPanel panelCentral = crearPanelCentral();

        // Ensamblar
        panelPrincipal.add(menu, BorderLayout.WEST);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
    }

    private JPanel crearMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(new Color(47, 49, 73)); // Azul oscuro
        menu.setPreferredSize(new Dimension(200, 700));

        // Logo
        JLabel logo = new JLabel("🎓");
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setFont(new Font("Arial", Font.PLAIN, 24));
        menu.add(logo);

        // Título
        JLabel titulo = new JLabel("TecNM");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        menu.add(titulo);

        menu.add(Box.createRigidArea(new Dimension(0, 20)));

        // Botones del menú
        String[] opciones = {"Instructores", "Cursos", "Asistencias"};
        String[] iconos = {"👨‍🏫", "📚", "✅"};

        for (int i = 0; i < opciones.length; i++) {
            menu.add(Box.createRigidArea(new Dimension(0, 10)));

            JLabel icono = new JLabel(iconos[i]);
            icono.setAlignmentX(Component.CENTER_ALIGNMENT);
            icono.setForeground(Color.WHITE);
            menu.add(icono);

            JButton boton = new JButton(opciones[i]);
            boton.setAlignmentX(Component.CENTER_ALIGNMENT);
            boton.setMaximumSize(new Dimension(180, 35));
            boton.setBackground(new Color(67, 69, 93));
            boton.setForeground(Color.WHITE);
            boton.setBorderPainted(false);
            boton.setFocusPainted(false);

            final int index = i;
            boton.addActionListener(e -> cambiarPanel(panelPrincipal, index + 1));

            menu.add(boton);
            menu.add(Box.createRigidArea(new Dimension(0, 5)));

            if (i < opciones.length - 1) {
                JSeparator separador = new JSeparator();
                separador.setForeground(new Color(100, 100, 120));
                menu.add(separador);
            }
        }

        menu.add(Box.createVerticalGlue());
        return menu;
    }

    private JPanel crearPanelCentral() {
        JPanel panelCentral = new JPanel(new CardLayout());

        // Crear los 3 paneles
        JPanel panelInstructores = crearPanelInstructores();
        JPanel panelCursos = crearPanelCursos();
        JPanel panelAsistencias = crearPanelAsistencias();

        // Agregar al CardLayout
        panelCentral.add(panelInstructores, "1");
        panelCentral.add(panelCursos, "2");
        panelCentral.add(panelAsistencias, "3");

        return panelCentral;
    }

    private void cambiarPanel(JPanel parent, int panelIndex) {
        CardLayout cardLayout = (CardLayout) ((JPanel) parent.getComponent(1)).getLayout();
        cardLayout.show((JPanel) parent.getComponent(1), String.valueOf(panelIndex));
    }

    private JPanel crearPanelInstructores() {
        JPanel panel = new JPanel(new BorderLayout());

        // Barra superior
        JPanel barraSuperior = new JPanel(new BorderLayout());
        barraSuperior.setBackground(new Color(100, 149, 237));
        barraSuperior.setPreferredSize(new Dimension(0, 60));

        JLabel titulo = new JLabel("  Gestión de Instructores");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        barraSuperior.add(titulo, BorderLayout.WEST);

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(4, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formulario.setBackground(Color.WHITE);

        JTextField txtNivel = new JTextField();
        JTextField txtInstitucion = new JTextField();
        JTextField txtAnioInicio = new JTextField();
        JTextField txtAnioFin = new JTextField();

        formulario.add(new JLabel("Nivel Académico:"));
        formulario.add(txtNivel);
        formulario.add(new JLabel("Institución:"));
        formulario.add(txtInstitucion);
        formulario.add(new JLabel("Año Inicio:"));
        formulario.add(txtAnioInicio);
        formulario.add(new JLabel("Año Fin:"));
        formulario.add(txtAnioFin);

        // Botones
        JPanel botones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar");
        JButton btnCancelar = new JButton("Cancelar");

        botones.add(btnAgregar);
        botones.add(btnCancelar);

        // Tabla
        String[] columnas = {"Nivel Académico", "Institución", "Año Inicio", "Año Fin"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // Acciones
        btnAgregar.addActionListener(e -> {
            if (!txtNivel.getText().isEmpty() && !txtInstitucion.getText().isEmpty()) {
                modelo.addRow(new Object[]{
                        txtNivel.getText(),
                        txtInstitucion.getText(),
                        txtAnioInicio.getText(),
                        txtAnioFin.getText()
                });
                txtNivel.setText("");
                txtInstitucion.setText("");
                txtAnioInicio.setText("");
                txtAnioFin.setText("");
            }
        });

        btnCancelar.addActionListener(e -> {
            txtNivel.setText("");
            txtInstitucion.setText("");
            txtAnioInicio.setText("");
            txtAnioFin.setText("");
        });

        // Organizar
        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.NORTH);
        superior.add(botones, BorderLayout.SOUTH);

        panel.add(barraSuperior, BorderLayout.NORTH);
        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelCursos() {
        JPanel panel = new JPanel(new BorderLayout());

        // Barra superior
        JPanel barraSuperior = new JPanel(new BorderLayout());
        barraSuperior.setBackground(new Color(60, 179, 113));
        barraSuperior.setPreferredSize(new Dimension(0, 60));

        JLabel titulo = new JLabel("  Gestión de Cursos");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        barraSuperior.add(titulo, BorderLayout.WEST);

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formulario.setBackground(Color.WHITE);

        JComboBox<String> cmbPeriodo = new JComboBox<>(new String[]{"Feb-Ene 2025", "Agos-Dic 2025"});
        JTextField txtNombre = new JTextField();
        JTextField txtClave = new JTextField();
        JTextField txtHorario = new JTextField();
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Presencial", "En línea", "Mixto"});

        formulario.add(new JLabel("Periodo:"));
        formulario.add(cmbPeriodo);
        formulario.add(new JLabel("Nombre del Curso:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Clave:"));
        formulario.add(txtClave);
        formulario.add(new JLabel("Horario:"));
        formulario.add(txtHorario);
        formulario.add(new JLabel("Tipo:"));
        formulario.add(cmbTipo);

        // Botones
        JPanel botones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar");
        JButton btnCancelar = new JButton("Cancelar");

        botones.add(btnAgregar);
        botones.add(btnCancelar);

        // Tabla
        String[] columnas = {"Periodo", "Nombre", "Clave", "Horario", "Tipo"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // Acciones
        btnAgregar.addActionListener(e -> {
            if (!txtNombre.getText().isEmpty() && !txtClave.getText().isEmpty()) {
                modelo.addRow(new Object[]{
                        cmbPeriodo.getSelectedItem(),
                        txtNombre.getText(),
                        txtClave.getText(),
                        txtHorario.getText(),
                        cmbTipo.getSelectedItem()
                });
                txtNombre.setText("");
                txtClave.setText("");
                txtHorario.setText("");
                cmbPeriodo.setSelectedIndex(0);
                cmbTipo.setSelectedIndex(0);
            }
        });

        btnCancelar.addActionListener(e -> {
            txtNombre.setText("");
            txtClave.setText("");
            txtHorario.setText("");
            cmbPeriodo.setSelectedIndex(0);
            cmbTipo.setSelectedIndex(0);
        });

        // Organizar
        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.NORTH);
        superior.add(botones, BorderLayout.SOUTH);

        panel.add(barraSuperior, BorderLayout.NORTH);
        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelAsistencias() {
        JPanel panel = new JPanel(new BorderLayout());

        // Barra superior
        JPanel barraSuperior = new JPanel(new BorderLayout());
        barraSuperior.setBackground(new Color(220, 20, 60));
        barraSuperior.setPreferredSize(new Dimension(0, 60));

        JLabel titulo = new JLabel("  Gestión de Asistencias");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        barraSuperior.add(titulo, BorderLayout.WEST);

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(8, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formulario.setBackground(Color.WHITE);

        JTextField txtNombre = new JTextField();
        JComboBox<String> cmbNivel = new JComboBox<>(new String[]{"Licenciatura", "Maestría", "Doctorado"});
        JTextField txtCurp = new JTextField();
        JTextField txtRfc = new JTextField();
        JComboBox<String> cmbDepto = new JComboBox<>(new String[]{"Ciencias Básicas", "Ingeniería", "Administración"});
        JComboBox<String> cmbJefe = new JComboBox<>(new String[]{"Sí", "No"});
        JTextField txtHorario = new JTextField();
        JComboBox<String> cmbContrato = new JComboBox<>(new String[]{"Honorarios", "Base"});

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Nivel Académico:"));
        formulario.add(cmbNivel);
        formulario.add(new JLabel("CURP:"));
        formulario.add(txtCurp);
        formulario.add(new JLabel("RFC:"));
        formulario.add(txtRfc);
        formulario.add(new JLabel("Departamento:"));
        formulario.add(cmbDepto);
        formulario.add(new JLabel("Jefe Inmediato:"));
        formulario.add(cmbJefe);
        formulario.add(new JLabel("Horario:"));
        formulario.add(txtHorario);
        formulario.add(new JLabel("Tipo Contrato:"));
        formulario.add(cmbContrato);

        // Botones
        JPanel botones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar");
        JButton btnCancelar = new JButton("Cancelar");

        botones.add(btnAgregar);
        botones.add(btnCancelar);

        // Tabla
        String[] columnas = {"Nombre", "Nivel", "CURP", "RFC", "Departamento", "Jefe", "Horario", "Contrato"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // Acciones
        btnAgregar.addActionListener(e -> {
            if (!txtNombre.getText().isEmpty() && !txtCurp.getText().isEmpty()) {
                modelo.addRow(new Object[]{
                        txtNombre.getText(),
                        cmbNivel.getSelectedItem(),
                        txtCurp.getText(),
                        txtRfc.getText(),
                        cmbDepto.getSelectedItem(),
                        cmbJefe.getSelectedItem(),
                        txtHorario.getText(),
                        cmbContrato.getSelectedItem()
                });
                // Limpiar campos
                txtNombre.setText("");
                txtCurp.setText("");
                txtRfc.setText("");
                txtHorario.setText("");
                cmbNivel.setSelectedIndex(0);
                cmbDepto.setSelectedIndex(0);
                cmbJefe.setSelectedIndex(0);
                cmbContrato.setSelectedIndex(0);
            }
        });

        btnCancelar.addActionListener(e -> {
            txtNombre.setText("");
            txtCurp.setText("");
            txtRfc.setText("");
            txtHorario.setText("");
            cmbNivel.setSelectedIndex(0);
            cmbDepto.setSelectedIndex(0);
            cmbJefe.setSelectedIndex(0);
            cmbContrato.setSelectedIndex(0);
        });

        // Organizar
        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.NORTH);
        superior.add(botones, BorderLayout.SOUTH);

        panel.add(barraSuperior, BorderLayout.NORTH);
        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }
}