package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.UsuarioController;
import vallegrade.edu.pe.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class UsuarioView extends JFrame {
    private JTable table;
    private UsuarioController controller;
    
    // Colores del tema
    private final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private final Color COLOR_SUCCESS = new Color(46, 204, 113);
    private final Color COLOR_DANGER = new Color(231, 76, 60);
    private final Color COLOR_WARNING = new Color(243, 156, 18);
    private final Color COLOR_HEADER = new Color(44, 62, 80);

    public UsuarioView() {
        controller = new UsuarioController();
        setTitle("Gestión de Usuarios");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(Color.WHITE);
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        // Panel superior con título mejorado
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(COLOR_PRIMARY);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        
        JLabel lblTitulo = new JLabel("Gestión de Usuarios", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        
        JLabel lblSubtitulo = new JLabel("Sistema de administración de usuarios", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblSubtitulo.setForeground(new Color(236, 240, 241));
        panelTitulo.add(lblSubtitulo, BorderLayout.SOUTH);
        
        add(panelTitulo, BorderLayout.NORTH);

        // Panel contenedor para la tabla con padding
        JPanel panelContenedor = new JPanel(new BorderLayout());
        panelContenedor.setBackground(Color.WHITE);
        panelContenedor.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Tabla mejorada
        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(38);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(52, 152, 219));
        table.setSelectionForeground(Color.WHITE);
        
        // Estilos para el header de la tabla
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(COLOR_HEADER);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        panelContenedor.add(scrollPane, BorderLayout.CENTER);
        
        add(panelContenedor, BorderLayout.CENTER);

        // Panel botones mejorado
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(236, 240, 241));
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(15, 20, 25, 20));

        // Botones modernos
        JButton btnCrear = crearBotonModerno("Crear Usuario", COLOR_SUCCESS, new Color(39, 174, 96));
        JButton btnActualizar = crearBotonModerno("Actualizar Usuario", COLOR_PRIMARY, new Color(31, 97, 141));
        JButton btnEliminar = crearBotonModerno("Eliminar Usuario", COLOR_DANGER, new Color(192, 57, 43));

        panelBotones.add(btnCrear);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        add(panelBotones, BorderLayout.SOUTH);

        // Eventos botones
        btnCrear.addActionListener(e -> crearUsuario());
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
    }

    private JButton crearBotonModerno(String texto, Color colorBase, Color colorHover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(colorBase);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(180, 50));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorHover);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorBase);
            }
        });
        
        return boton;
    }

    public void cargarDatos() {
        String[] columnas = {"ID", "Nombres", "Email", "Password", "Dirección", "Celular", "Provider", "Status"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<Usuario> usuarios = controller.listarUsuarios();

        for (Usuario usuario : usuarios) {
            Object[] fila = {usuario.getId(), usuario.getNombres(), usuario.getEmail(), 
                           usuario.getPassword(), usuario.getDireccion(), usuario.getCelular(), 
                           usuario.getProvider(), usuario.getStatus()};
            modelo.addRow(fila);
        }

        table.setModel(modelo);
        
        // Aplicar renderizador personalizado a todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, 
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    if (!isSelected) {
                        c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 249, 249));
                    }
                    setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
                    return c;
                }
            });
        }
        
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
    }

    private void crearUsuario() {
        JDialog dialog = new JDialog(this, "Crear Nuevo Usuario", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(500, 550);
        dialog.setLocationRelativeTo(this);

        // Panel principal con padding
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        mainPanel.setBackground(Color.WHITE);

        // Título del formulario
        JLabel titulo = new JLabel("Complete los datos del usuario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(COLOR_HEADER);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(titulo);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Campos del formulario
        JTextField txtNombres = crearCampoFormulario(mainPanel, "Nombres completos:", true);
        JTextField txtEmail = crearCampoFormulario(mainPanel, "Email:", true);
        JPasswordField txtPassword = crearCampoPasswordFormulario(mainPanel, "Contraseña:", true);
        JTextField txtDireccion = crearCampoFormulario(mainPanel, "Dirección:", false);
        JTextField txtCelular = crearCampoFormulario(mainPanel, "Celular:", true);
        JTextField txtProvider = crearCampoFormulario(mainPanel, "Provider:", false);
        JTextField txtStatus = crearCampoFormulario(mainPanel, "Status:", false);

        // Valores por defecto
        txtProvider.setText("local");
        txtStatus.setText("activo");

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        dialog.add(scrollPane, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
        panelBotones.setBackground(new Color(236, 240, 241));
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setPreferredSize(new Dimension(110, 38));
        btnCancelar.setBackground(new Color(149, 165, 166));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(e -> dialog.dispose());

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGuardar.setPreferredSize(new Dimension(110, 38));
        btnGuardar.setBackground(COLOR_SUCCESS);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnGuardar.addActionListener(e -> {
            String nombres = txtNombres.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();
            String direccion = txtDireccion.getText().trim();
            String celular = txtCelular.getText().trim();
            String provider = txtProvider.getText().trim();
            String status = txtStatus.getText().trim();

            if (nombres.isEmpty() || email.isEmpty() || password.isEmpty() || celular.isEmpty()) {
                mostrarMensajeError("Por favor complete todos los campos obligatorios");
                return;
            }

            // Confirmación antes de crear
            int confirm = mostrarDialogoConfirmacion(
                "Confirmar Creación",
                "¿Está seguro que desea crear este usuario?\n\n" +
                "Nombres: " + nombres + "\n" +
                "Email: " + email
            );

            if (confirm == JOptionPane.YES_OPTION) {
                Usuario usuario = new Usuario();
                usuario.setNombres(nombres);
                usuario.setEmail(email);
                usuario.setPassword(password);
                usuario.setDireccion(direccion);
                usuario.setCelular(celular);
                usuario.setProvider(provider.isEmpty() ? "local" : provider);
                usuario.setStatus(status.isEmpty() ? "activo" : status);

                controller.crearUsuario(usuario);
                mostrarMensajeExito("Usuario creado exitosamente");
                cargarDatos();
                dialog.dispose();
            }
        });

        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);
        dialog.add(panelBotones, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void actualizarUsuario() {
        JDialog dialog = new JDialog(this, "Actualizar Usuario", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        mainPanel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Actualizar datos del usuario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(COLOR_HEADER);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(titulo);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JTextField txtId = crearCampoFormulario(mainPanel, "ID del usuario:", true);
        JTextField txtNombres = crearCampoFormulario(mainPanel, "Nombres completos:", true);
        JTextField txtEmail = crearCampoFormulario(mainPanel, "Email:", true);
        JPasswordField txtPassword = crearCampoPasswordFormulario(mainPanel, "Contraseña:", true);
        JTextField txtDireccion = crearCampoFormulario(mainPanel, "Dirección:", false);
        JTextField txtCelular = crearCampoFormulario(mainPanel, "Celular:", true);
        JTextField txtProvider = crearCampoFormulario(mainPanel, "Provider:", false);
        JTextField txtStatus = crearCampoFormulario(mainPanel, "Status:", false);

        txtProvider.setText("local");
        txtStatus.setText("activo");

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        dialog.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
        panelBotones.setBackground(new Color(236, 240, 241));
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setPreferredSize(new Dimension(110, 38));
        btnCancelar.setBackground(new Color(149, 165, 166));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(e -> dialog.dispose());

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnActualizar.setPreferredSize(new Dimension(110, 38));
        btnActualizar.setBackground(COLOR_PRIMARY);
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorderPainted(false);
        btnActualizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnActualizar.addActionListener(e -> {
            String idStr = txtId.getText().trim();
            String nombres = txtNombres.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();
            String direccion = txtDireccion.getText().trim();
            String celular = txtCelular.getText().trim();
            String provider = txtProvider.getText().trim();
            String status = txtStatus.getText().trim();

            if (idStr.isEmpty() || nombres.isEmpty() || email.isEmpty() || password.isEmpty() || celular.isEmpty()) {
                mostrarMensajeError("Por favor complete todos los campos obligatorios");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException ex) {
                mostrarMensajeError("El ID debe ser un número válido");
                return;
            }

            // Confirmación antes de actualizar
            int confirm = mostrarDialogoConfirmacion(
                "Confirmar Actualización",
                "¿Está seguro que desea actualizar el usuario ID " + id + "?\n\n" +
                "Nuevos datos:\n" +
                "Nombres: " + nombres + "\n" +
                "Email: " + email
            );

            if (confirm == JOptionPane.YES_OPTION) {
                Usuario usuario = new Usuario();
                usuario.setId(id);
                usuario.setNombres(nombres);
                usuario.setEmail(email);
                usuario.setPassword(password);
                usuario.setDireccion(direccion);
                usuario.setCelular(celular);
                usuario.setProvider(provider.isEmpty() ? "local" : provider);
                usuario.setStatus(status.isEmpty() ? "activo" : status);

                controller.actualizarUsuario(usuario);
                mostrarMensajeExito("Usuario actualizado exitosamente");
                cargarDatos();
                dialog.dispose();
            }
        });

        panelBotones.add(btnCancelar);
        panelBotones.add(btnActualizar);
        dialog.add(panelBotones, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void eliminarUsuario() {
        String idStr = JOptionPane.showInputDialog(this, 
            "Ingrese el ID del usuario a eliminar:", 
            "Eliminar Usuario", 
            JOptionPane.QUESTION_MESSAGE);
            
        if (idStr == null || idStr.trim().isEmpty()) return;
        
        int id;
        try {
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            mostrarMensajeError("El ID debe ser un número válido");
            return;
        }

        // Confirmación de eliminación
        int confirm = mostrarDialogoAdvertencia(
            "¡ADVERTENCIA! Confirmar Eliminación",
            "¿Está ABSOLUTAMENTE SEGURO que desea eliminar el usuario con ID " + id + "?\n\n" +
            "⚠️ Esta acción es IRREVERSIBLE y eliminará permanentemente:\n" +
            "   • Todos los datos del usuario\n" +
            "   • Toda la información asociada\n\n" +
            "¿Desea continuar con la eliminación?"
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.eliminarUsuario(id);
            mostrarMensajeExito("Usuario eliminado exitosamente");
            cargarDatos();
        }
    }

    private JTextField crearCampoFormulario(JPanel panel, String label, boolean obligatorio) {
        JLabel lbl = new JLabel(label + (obligatorio ? " *" : ""));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(obligatorio ? COLOR_HEADER : new Color(127, 140, 141));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));

        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.setPreferredSize(new Dimension(440, 35));
        txt.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txt.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(txt);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        return txt;
    }

    private JPasswordField crearCampoPasswordFormulario(JPanel panel, String label, boolean obligatorio) {
        JLabel lbl = new JLabel(label + (obligatorio ? " *" : ""));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(obligatorio ? COLOR_HEADER : new Color(127, 140, 141));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));

        JPasswordField txt = new JPasswordField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.setPreferredSize(new Dimension(440, 35));
        txt.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txt.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(txt);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        return txt;
    }

    private void mostrarMensajeExito(String mensaje) {
        JOptionPane.showMessageDialog(this,
                mensaje,
                "Operación Exitosa",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    private int mostrarDialogoConfirmacion(String titulo, String mensaje) {
        return JOptionPane.showConfirmDialog(this,
                mensaje,
                titulo,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
    }

    private int mostrarDialogoAdvertencia(String titulo, String mensaje) {
        return JOptionPane.showConfirmDialog(this,
                mensaje,
                titulo,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new UsuarioView().setVisible(true);
        });
    }
}