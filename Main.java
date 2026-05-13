import javax.swing.*;
import java.awt.*;
import java.io.*; // <--- LIBRERÍA AGREGADA PARA LEER/ESCRIBIR ARCHIVOS

// Clase Usuario
class Usuario {
    private String nombreUsuario;
    private String contrasena;

    // Constructor
    public Usuario(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
    }

    // Validar acceso del usuario
    public boolean Validar_Acceso(String usuario, String contrasena) {
        return nombreUsuario.equals(usuario) && this.contrasena.equals(contrasena);
    }

    // Obtener nombre de usuario
    public String GetNombreUsuario() {
        return nombreUsuario;
    }

    // Obtener contraseña (AGREGADO PARA GUARDAR EN EL TXT)
    public String GetContrasena() {
        return contrasena;
    }
}

// Clase principal
public class Main extends JFrame {

    CardLayout cardLayout;
    JPanel panelPrincipal;

    JTextField txtLoginUsuario;
    JPasswordField txtLoginContrasena;

    JTextField txtRegistroUsuario;
    JPasswordField txtRegistroContrasena;

    Usuario[] usuarios = new Usuario[20];
    int contadorUsuarios = 0;

    // Constructor principal
    public Main() {
        setTitle("Sistema de Login");
        setSize(700, 500); // ventana más grande
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Cargar_Usuarios_Archivo(); // <--- CARGAMOS LOS USUARIOS AL ABRIR EL PROGRAMA

        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);

        panelPrincipal.add(CrearPantallaInicio(), "inicio");
        panelPrincipal.add(CrearPantallaLogin(), "login");
        panelPrincipal.add(CrearPantallaRegistro(), "registro");

        add(panelPrincipal);

        setVisible(true);
    }

    // Pantalla de inicio (MENÚ PRINCIPAL)
    public JPanel CrearPantallaInicio() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("--- Bienvenido ---");
        titulo.setFont(new Font("Arial", Font.BOLD, 34));
        titulo.setBounds(220, 50, 350, 50);
        panel.add(titulo);

        JButton btnRegistro = new JButton("1. Registrarse");
        btnRegistro.setFont(new Font("Arial", Font.PLAIN, 22));
        btnRegistro.setBounds(220, 140, 250, 50);

        JButton btnLogin = new JButton("2. Iniciar sesión");
        btnLogin.setFont(new Font("Arial", Font.PLAIN, 22));
        btnLogin.setBounds(220, 210, 250, 50);

        JButton btnSalir = new JButton("3. Salir");
        btnSalir.setFont(new Font("Arial", Font.PLAIN, 22));
        btnSalir.setBounds(220, 280, 250, 50);

        panel.add(btnRegistro);
        panel.add(btnLogin);
        panel.add(btnSalir);

        btnRegistro.addActionListener(e -> cardLayout.show(panelPrincipal, "registro"));
        btnLogin.addActionListener(e -> cardLayout.show(panelPrincipal, "login"));
        btnSalir.addActionListener(e -> System.exit(0));

        return panel;
    }

    // Pantalla de login
    public JPanel CrearPantallaLogin() {
        JPanel contenedor = new JPanel(new GridBagLayout());
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(450, 300));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        JLabel titulo = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        gbc.gridx = 0;
        gbc.gridy = y++;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        // Usuario
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        txtLoginUsuario = new JTextField(15);
        txtLoginUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtLoginUsuario, gbc);
        y++;

        // Contraseña
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        txtLoginContrasena = new JPasswordField(15);
        txtLoginContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtLoginContrasena, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;

        JPanel botones = new JPanel();

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 18));

        botones.add(btnIngresar);
        botones.add(btnVolver);

        panel.add(botones, gbc);

        btnIngresar.addActionListener(e -> Iniciar_Sesion());
        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "inicio"));

        contenedor.add(panel);
        return contenedor;
    }

    // Pantalla de registro
    public JPanel CrearPantallaRegistro() {
        JPanel contenedor = new JPanel(new GridBagLayout());
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(500, 320));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        JLabel titulo = new JLabel("Registro de Usuario", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        gbc.gridx = 0;
        gbc.gridy = y++;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        // Nuevo usuario
        JLabel lblUsuario = new JLabel("Nuevo Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        txtRegistroUsuario = new JTextField(15);
        txtRegistroUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtRegistroUsuario, gbc);
        y++;

        // Nueva contraseña
        JLabel lblContrasena = new JLabel("Nueva Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        txtRegistroContrasena = new JPasswordField(15);
        txtRegistroContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtRegistroContrasena, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;

        JPanel botones = new JPanel();

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 18));

        botones.add(btnRegistrar);
        botones.add(btnVolver);

        panel.add(botones, gbc);

        btnRegistrar.addActionListener(e -> Registrar_Usuario());
        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "inicio"));

        contenedor.add(panel);
        return contenedor;
    }

    // Registrar usuario
    public void Registrar_Usuario() {
        String uNew = txtRegistroUsuario.getText();
        String cNew = new String(txtRegistroContrasena.getPassword());

        if (!Validar_Dato(uNew) || !Validar_Dato(cNew)) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos");
            return;
        }

        if (!uNew.matches("[a-zA-Z0-9]+")) {
            JOptionPane.showMessageDialog(null, "Error al registrar usuario.\nUtilice solo letras y números.");
            return;
        }

        if (Usuario_Existe(uNew)) {
            JOptionPane.showMessageDialog(null, "El nombre de usuario ya está en uso.");
            return;
        }

        usuarios[contadorUsuarios] = new Usuario(uNew, cNew);
        contadorUsuarios++;

        Guardar_Usuario_Archivo(uNew, cNew); // <--- GUARDAMOS EL USUARIO EN EL TXT

        JOptionPane.showMessageDialog(null, "Registro exitoso");

        txtRegistroUsuario.setText("");
        txtRegistroContrasena.setText("");
    }

    // Iniciar sesión
    public void Iniciar_Sesion() {
        String usuario = txtLoginUsuario.getText();
        String contrasena = new String(txtLoginContrasena.getPassword());

        boolean acceso = false;
        int i = 0;

        while (i < contadorUsuarios) {
            if (usuarios[i].Validar_Acceso(usuario, contrasena)) {
                acceso = true;
                break;
            }
            i++;
        }

        Mostrar_Mensaje_Acceso(acceso, usuario);
    }

    // Validar dato ingresado
    public boolean Validar_Dato(String dato) {
        return dato != null && !dato.trim().isEmpty();
    }

    // Verificar si usuario existe
    public boolean Usuario_Existe(String usuario) {
        int i = 0;
        while (i < contadorUsuarios) {
            if (usuarios[i].GetNombreUsuario().equals(usuario)) {
                return true;
            }
            i++;
        }
        return false;
    }

    // Mostrar mensaje de acceso
    public void Mostrar_Mensaje_Acceso(boolean acceso, String usuario) {
        if (acceso) {
            JOptionPane.showMessageDialog(null, "Bienvenido " + usuario);
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
        }
    }

    // ========================================================================
    // NUEVOS MÉTODOS PARA GUARDAR Y LEER EL ARCHIVO DE TEXTO
    // ========================================================================

    // Método para cargar los usuarios desde el archivo TXT al iniciar
    public void Cargar_Usuarios_Archivo() {
        try {
            File archivo = new File("usuarios.txt");
            if (!archivo.exists()) {
                return; // Si el archivo no existe (es la primera vez), no hace nada
            }

            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            
            // Lee línea por línea el archivo
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(","); 
                if (datos.length == 2 && contadorUsuarios < usuarios.length) {
                    usuarios[contadorUsuarios] = new Usuario(datos[0], datos[1]);
                    contadorUsuarios++;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
    }

    // Método para guardar un nuevo usuario en el archivo TXT
    public void Guardar_Usuario_Archivo(String usuario, String contrasena) {
        try {
            // El 'true' significa que va a añadir texto al final, sin borrar lo anterior
            FileWriter fw = new FileWriter("usuarios.txt", true); 
            fw.write(usuario + "," + contrasena + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo: " + e.getMessage());
        }
    }

    // Método principal
    public static void main(String[] args) {
        new Main();
    }
}
