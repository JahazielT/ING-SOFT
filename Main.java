import javax.swing.*;
import java.awt.*;
import java.io.*; //LIBRERÍA AGREGADA PARA LEER/ESCRIBIR ARCHIVOS

// Clase Usuario
class Usuario {
    private String nombreUsuario;
    private String contrasena;
    private String cedula;
    private String direccion;
    private int edad;
    private boolean datosActualizados;

    // Constructor para nuevo usuario (solo usuario y contraseña)
    public Usuario(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.cedula = "";
        this.direccion = "";
        this.edad = 0;
        this.datosActualizados = false;
    }

    // Constructor para cargar usuario desde TXT con todos los datos
    public Usuario(String nombreUsuario, String contrasena, String cedula, String direccion, int edad) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.cedula = cedula;
        this.direccion = direccion;
        this.edad = edad;
        this.datosActualizados = true;
    }

    // Validar acceso del usuario
    public boolean Validar_Acceso(String usuario, String contrasena) {
        return nombreUsuario.equals(usuario) && this.contrasena.equals(contrasena);
    }

    // Actualizar datos personales
    public void actualizarDatos(String cedula, String direccion, int edad) {
        this.cedula = cedula;
        this.direccion = direccion;
        this.edad = edad;
        this.datosActualizados = true;
    }

    // Getters
    public String GetNombreUsuario() { return nombreUsuario; }
    public String GetContrasena() { return contrasena; }
    public String getCedula() { return cedula; }
    public String getDireccion() { return direccion; }
    public int getEdad() { return edad; }
    public boolean tieneDatosActualizados() { return datosActualizados; }

    // Formato para guardar en el TXT
    public String aLineaTxt() {
        if (datosActualizados) {
            return nombreUsuario + "," + contrasena + "," + cedula + "," + direccion + "," + edad;
        } else {
            return nombreUsuario + "," + contrasena;
        }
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

    // Campos para la actualización de datos
    JTextField txtCedula;
    JTextField txtDireccion;
    JTextField txtEdad;
    JLabel lblTituloSesion;
    JLabel lblTituloActualizar;

    Usuario[] usuarios = new Usuario[20];
    int contadorUsuarios = 0;
    Usuario usuarioLogueado = null; // Para saber quién está en el sistema

    // Constructor principal
    public Main() {
        setTitle("Sistema de Login");
        setSize(700, 500); // ventana más grande
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // CARGAMOS LOS USUARIOS AL ABRIR EL PROGRAMA
        Cargar_Usuarios_Archivo(); 

        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);

        panelPrincipal.add(CrearPantallaInicio(), "inicio");
        panelPrincipal.add(CrearPantallaLogin(), "login");
        panelPrincipal.add(CrearPantallaRegistro(), "registro");
        panelPrincipal.add(CrearPantallaSesion(), "sesion"); // Nueva pantalla
        panelPrincipal.add(CrearPantallaActualizar(), "actualizar"); // Nueva pantalla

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

    // Pantalla de registro (SOLO USUARIO Y CONTRASEÑA)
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

    // Pantalla de Sesión (Menú de opciones)
    public JPanel CrearPantallaSesion() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        lblTituloSesion = new JLabel("Bienvenido");
        lblTituloSesion.setFont(new Font("Times New Roman", Font.BOLD, 28));
        lblTituloSesion.setHorizontalAlignment(SwingConstants.CENTER);
        lblTituloSesion.setBounds(0, 50, 700, 40);
        panel.add(lblTituloSesion);

        JButton btnActualizar = new JButton("1. Actualizar mis datos");
        btnActualizar.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        btnActualizar.setBounds(225, 130, 250, 40);

        JButton btnVer = new JButton("2. Ver mis datos");
        btnVer.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        btnVer.setBounds(225, 190, 250, 40);

        JButton btnCerrarSesion = new JButton("3. Cerrar sesión");
        btnCerrarSesion.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        btnCerrarSesion.setBounds(225, 250, 250, 40);

        panel.add(btnActualizar);
        panel.add(btnVer);
        panel.add(btnCerrarSesion);

        btnActualizar.addActionListener(e -> {
            lblTituloActualizar.setText("Actualizando datos de: " + usuarioLogueado.GetNombreUsuario());
            // Si ya tiene datos, los mostramos en los campos
            if (usuarioLogueado.tieneDatosActualizados()) {
                txtCedula.setText(usuarioLogueado.getCedula());
                txtDireccion.setText(usuarioLogueado.getDireccion());
                txtEdad.setText(String.valueOf(usuarioLogueado.getEdad()));
            } else {
                txtCedula.setText("");
                txtDireccion.setText("");
                txtEdad.setText("");
            }
            cardLayout.show(panelPrincipal, "actualizar");
        });

        btnVer.addActionListener(e -> Mostrar_Datos());
        
        btnCerrarSesion.addActionListener(e -> {
            usuarioLogueado = null; // Cerramos sesión
            txtLoginUsuario.setText("");
            txtLoginContrasena.setText("");
            cardLayout.show(panelPrincipal, "inicio");
        });

        return panel;
    }

    // Pantalla para actualizar Cédula, Dirección y Edad
    public JPanel CrearPantallaActualizar() {
        JPanel contenedor = new JPanel(new GridBagLayout());
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTituloActualizar = new JLabel("Actualizando datos de: ", SwingConstants.CENTER);
        lblTituloActualizar.setFont(new Font("Times New Roman", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTituloActualizar, gbc);

        gbc.gridwidth = 1;
        
        JLabel lblCedula = new JLabel("Número de cédula:", SwingConstants.CENTER);
        lblCedula.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panel.add(lblCedula, gbc);

        txtCedula = new JTextField(15);
        txtCedula.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(txtCedula, gbc);

        JLabel lblDireccion = new JLabel("Dirección:", SwingConstants.CENTER);
        lblDireccion.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(lblDireccion, gbc);

        txtDireccion = new JTextField(15);
        txtDireccion.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(txtDireccion, gbc);

        JLabel lblEdad = new JLabel("Edad:", SwingConstants.CENTER);
        lblEdad.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(lblEdad, gbc);

        txtEdad = new JTextField(15);
        txtEdad.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        panel.add(txtEdad, gbc);

        JPanel panelBotones = new JPanel();
        JButton btnGuardar = new JButton("Guardar cambios");
        btnGuardar.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Times New Roman", Font.PLAIN, 16));

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        panel.add(panelBotones, gbc);

        btnGuardar.addActionListener(e -> Guardar_Actualizacion());
        btnCancelar.addActionListener(e -> cardLayout.show(panelPrincipal, "sesion"));

        contenedor.add(panel);
        return contenedor;
    }

    // Registrar usuario
    public void Registrar_Usuario() {
        String uNew = txtRegistroUsuario.getText().trim();
        String cNew = new String(txtRegistroContrasena.getPassword());

        if (!Validar_Dato(uNew) || !Validar_Dato(cNew)) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos");
            return;
        }

        // VALIDACIÓN: El nombre de usuario puede contener letras y espacios
        // Se agregó un espacio en blanco antes de cerrar el corchete ]
        if (!uNew.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre de usuario solo puede tener letras.");
            return;
        }

        // Límite de contraseña de 8 a 12
        if (cNew.length() < 8 || cNew.length() > 12) {
            JOptionPane.showMessageDialog(null, "La contraseña debe tener entre 8 y 12 caracteres.");
            return;
        }

        if (Usuario_Existe(uNew)) {
            JOptionPane.showMessageDialog(null, "El nombre de usuario ya está en uso.");
            return;
        }

        usuarios[contadorUsuarios] = new Usuario(uNew, cNew);
        // GUARDAMOS EL USUARIO EN EL TXT (Solo usuario y pass por ahora)
        Guardar_Usuario_Archivo(usuarios[contadorUsuarios]); 
        contadorUsuarios++;

        JOptionPane.showMessageDialog(null, "Registro exitoso");

        txtRegistroUsuario.setText("");
        txtRegistroContrasena.setText("");
        cardLayout.show(panelPrincipal, "inicio");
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
                usuarioLogueado = usuarios[i]; // Guardamos el usuario actual
                break;
            }
            i++;
        }

        if (acceso) {
            lblTituloSesion.setText("Bienvenido " + usuarioLogueado.GetNombreUsuario());
            cardLayout.show(panelPrincipal, "sesion");
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
        }
    }

    // Lógica para guardar la actualización de datos
    public void Guardar_Actualizacion() {
        String ced = txtCedula.getText().trim();
        String dir = txtDireccion.getText().trim();
        String edadTxt = txtEdad.getText().trim();

        // VALIDACIÓN DE CÉDULA: no vacía, solo números, EXACTAMENTE 10 DÍGITOS
        if (ced.isEmpty() || !ced.matches("[0-9]+") || ced.length() != 10) {
            JOptionPane.showMessageDialog(null, "La cédula debe contener solo números y tener exactamente 10 dígitos.");
            return;
        }

        // Validación de Cédula única (ignorando al propio usuario que edita)
        if (Cedula_Existe(ced, usuarioLogueado.GetNombreUsuario())) {
            JOptionPane.showMessageDialog(null, "Esta cédula ya se encuentra registrada en otra cuenta.");
            return;
        }

        // Validación de Dirección: no vacía, máximo 250
        if (dir.isEmpty() || dir.length() > 250) {
            JOptionPane.showMessageDialog(null, "La dirección no puede estar vacía y debe tener máximo 250 caracteres.");
            return;
        }

        // Validación de Edad: min 18, max 65
        int edadInt;
        try {
            edadInt = Integer.parseInt(edadTxt);
            if (edadInt < 18 || edadInt > 65) {
                JOptionPane.showMessageDialog(null, "La edad debe estar entre 18 y 65 años.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La edad debe ser un número válido.");
            return;
        }

        // Actualizamos los datos del objeto
        usuarioLogueado.actualizarDatos(ced, dir, edadInt);
        
        // Como se actualizaron datos, debemos reescribir todo el TXT
        Sobrescribir_Todos_Los_Usuarios();

        JOptionPane.showMessageDialog(null, "Datos actualizados correctamente.");
        cardLayout.show(panelPrincipal, "sesion");
    }

    // Mostrar datos del usuario (MODIFICADO PARA MOSTRAR EL NOMBRE ARRIBA DE LA CÉDULA)
    public void Mostrar_Datos() {
        if (!usuarioLogueado.tieneDatosActualizados()) {
            JOptionPane.showMessageDialog(null, "Aún no has actualizado tus datos personales.");
        } else {
            String mensaje = "Datos personales:\n\n"
                           + "Nombre: " + usuarioLogueado.GetNombreUsuario() + "\n"
                           + "Cédula: " + usuarioLogueado.getCedula() + "\n"
                           + "Dirección: " + usuarioLogueado.getDireccion() + "\n"
                           + "Edad: " + usuarioLogueado.getEdad();
            JOptionPane.showMessageDialog(null, mensaje, "Mis Datos", JOptionPane.INFORMATION_MESSAGE);
        }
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

    // Verificar si la cédula existe en OTRO usuario
    public boolean Cedula_Existe(String cedula, String usuarioAExcluir) {
        for (int i = 0; i < contadorUsuarios; i++) {
            if (usuarios[i].tieneDatosActualizados() && usuarios[i].getCedula().equals(cedula)) {
                if (usuarioAExcluir != null && usuarios[i].GetNombreUsuario().equals(usuarioAExcluir)) {
                    continue; 
                }
                return true;
            }
        }
        return false;
    }

    // Método para cargar los usuarios desde el archivo TXT al iniciar
    public void Cargar_Usuarios_Archivo() {
        try {
            File archivo = new File("usuarios.txt");
            if (!archivo.exists()) {
                return; 
            }
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(","); 
                if (contadorUsuarios < usuarios.length) {
                    if (datos.length == 2) {
                        usuarios[contadorUsuarios] = new Usuario(datos[0], datos[1]);
                    } else if (datos.length == 5) {
                        usuarios[contadorUsuarios] = new Usuario(datos[0], datos[1], datos[2], datos[3], Integer.parseInt(datos[4]));
                    }
                    contadorUsuarios++;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
    }

    // Método para guardar un nuevo usuario en el archivo TXT (Anexar)
    public void Guardar_Usuario_Archivo(Usuario u) {
        try {
            FileWriter fw = new FileWriter("usuarios.txt", true); 
            fw.write(u.aLineaTxt() + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo: " + e.getMessage());
        }
    }

    // Método para sobrescribir todo el TXT (Cuando se actualizan datos)
    public void Sobrescribir_Todos_Los_Usuarios() {
        try {
            FileWriter fw = new FileWriter("usuarios.txt", false); // false = sobrescribir
            for (int i = 0; i < contadorUsuarios; i++) {
                fw.write(usuarios[i].aLineaTxt() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al sobrescribir el archivo: " + e.getMessage());
        }
    }

    // Método principal
    public static void main(String[] args) {
        new Main();
    }
}