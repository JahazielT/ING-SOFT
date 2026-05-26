import javax.swing.*;
import java.awt.*;
import java.io.*; 

// Clase Usuario
class Usuario {
    private String nombreUsuario;
    private String contrasena;
    private String cedula;
    private String direccion;
    private int edad;
    private boolean datosActualizados;

    public Usuario(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.cedula = "";
        this.direccion = "";
        this.edad = 0;
        this.datosActualizados = false;
    }

    public Usuario(String nombreUsuario, String contrasena, String cedula, String direccion, int edad) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.cedula = cedula;
        this.direccion = direccion;
        this.edad = edad;
        this.datosActualizados = true;
    }

    public boolean Validar_Acceso(String usuario, String contrasena) {
        return nombreUsuario.equals(usuario) && this.contrasena.equals(contrasena);
    }

    public void actualizarDatos(String cedula, String direccion, int edad) {
        this.cedula = cedula;
        this.direccion = direccion;
        this.edad = edad;
        this.datosActualizados = true;
    }

    public String GetNombreUsuario() { return nombreUsuario; }
    public String GetContrasena() { return contrasena; }
    public String getCedula() { return cedula; }
    public String getDireccion() { return direccion; }
    public int getEdad() { return edad; }
    public boolean tieneDatosActualizados() { return datosActualizados; }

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

    JTextField txtCedula;
    JTextField txtDireccion;
    JTextField txtEdad;
    JLabel lblTituloSesion;
    JLabel lblTituloActualizar;

    Usuario[] usuarios = new Usuario[20];
    int contadorUsuarios = 0;
    Usuario usuarioLogueado = null; 

    public Main() {
        setTitle("Sistema de Login");
        setSize(700, 500); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Cargar_Usuarios_Archivo(); 

        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);

        panelPrincipal.add(CrearPantallaInicio(), "inicio");
        panelPrincipal.add(CrearPantallaLogin(), "login");
        panelPrincipal.add(CrearPantallaRegistro(), "registro");
        panelPrincipal.add(CrearPantallaSesion(), "sesion"); 
        panelPrincipal.add(CrearPantallaActualizar(), "actualizar"); 

        add(panelPrincipal);

        setVisible(true);
    }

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

        gbc.gridx = 0; gbc.gridy = y++; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        txtLoginUsuario = new JTextField(15);
        txtLoginUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtLoginUsuario, gbc);
        y++;

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        txtLoginContrasena = new JPasswordField(15);
        txtLoginContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtLoginContrasena, gbc);
        y++;

        gbc.gridx = 0; gbc.gridy = y; gbc.gridwidth = 2;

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

        gbc.gridx = 0; gbc.gridy = y++; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        JLabel lblUsuario = new JLabel("Nuevo Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        txtRegistroUsuario = new JTextField(15);
        txtRegistroUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtRegistroUsuario, gbc);
        y++;

        JLabel lblContrasena = new JLabel("Nueva Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        txtRegistroContrasena = new JPasswordField(15);
        txtRegistroContrasena.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(txtRegistroContrasena, gbc);
        y++;

        gbc.gridx = 0; gbc.gridy = y; gbc.gridwidth = 2;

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
            usuarioLogueado = null; 
            txtLoginUsuario.setText("");
            txtLoginContrasena.setText("");
            cardLayout.show(panelPrincipal, "inicio");
        });

        return panel;
    }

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

    public void Registrar_Usuario() {
        String uNew = txtRegistroUsuario.getText().trim();
        String cNew = new String(txtRegistroContrasena.getPassword());

        if (!Validar_Dato(uNew) || !Validar_Dato(cNew)) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos");
            return;
        }

        if (!uNew.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre de usuario solo puede tener letras.");
            return;
        }

        if (cNew.length() < 8 || cNew.length() > 12) {
            JOptionPane.showMessageDialog(null, "La contraseña debe tener entre 8 y 12 caracteres.");
            return;
        }

        if (Usuario_Existe(uNew)) {
            JOptionPane.showMessageDialog(null, "El nombre de usuario ya está en uso.");
            return;
        }

        usuarios[contadorUsuarios] = new Usuario(uNew, cNew);
        Guardar_Usuario_Archivo(usuarios[contadorUsuarios]); 
        contadorUsuarios++;

        JOptionPane.showMessageDialog(null, "Registro exitoso");

        txtRegistroUsuario.setText("");
        txtRegistroContrasena.setText("");
        cardLayout.show(panelPrincipal, "inicio");
    }

    public void Iniciar_Sesion() {
        String usuario = txtLoginUsuario.getText();
        String contrasena = new String(txtLoginContrasena.getPassword());

        boolean acceso = false;
        int i = 0;

        while (i < contadorUsuarios) {
            if (usuarios[i].Validar_Acceso(usuario, contrasena)) {
                acceso = true;
                usuarioLogueado = usuarios[i]; 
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

    public void Guardar_Actualizacion() {
        String ced = txtCedula.getText().trim();
        String dir = txtDireccion.getText().trim();
        String edadTxt = txtEdad.getText().trim();

        // 1. Validar si la cédula está vacía, tiene letras o le faltan números (Tu mensaje original)
        if (ced.isEmpty() || !ced.matches("[0-9]+") || ced.length() != 10) {
            JOptionPane.showMessageDialog(null, "La cédula debe contener solo números y tener exactamente 10 dígitos.");
            return;
        }

        // 2. Validar que la cédula sea matemáticamente correcta (El mensaje nuevo)
        if (!Validar_Cedula(ced)) {
            JOptionPane.showMessageDialog(null, "La cédula ingresada no es correcta o no es válida.");
            return;
        }

        // 3. Validar si la cédula ya existe en otra cuenta
        if (Cedula_Existe(ced, usuarioLogueado.GetNombreUsuario())) {
            JOptionPane.showMessageDialog(null, "Esta cédula ya se encuentra registrada en otra cuenta.");
            return;
        }

        // 4. Validar la dirección
        if (dir.isEmpty() || dir.length() > 250) {
            JOptionPane.showMessageDialog(null, "La dirección no puede estar vacía y debe tener máximo 250 caracteres.");
            return;
        }

        // 5. Validar la Edad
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

        usuarioLogueado.actualizarDatos(ced, dir, edadInt);
        Sobrescribir_Todos_Los_Usuarios();

        JOptionPane.showMessageDialog(null, "Datos actualizados correctamente.");
        cardLayout.show(panelPrincipal, "sesion");
    }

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

    public boolean Validar_Dato(String dato) {
        return dato != null && !dato.trim().isEmpty();
    }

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

    public boolean Validar_Cedula(String cedula) {
        if (cedula == null || cedula.length() != 10 || !cedula.matches("[0-9]+")) {
            return false;
        }
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || (provincia > 24 && provincia != 30)) {
            return false;
        }
        int tercerDigito = Integer.parseInt(cedula.substring(2, 3));
        if (tercerDigito >= 6) {
            return false; 
        }
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int verificador = Integer.parseInt(cedula.substring(9, 10));
        int suma = 0;
        int digito;
        for (int i = 0; i < 9; i++) {
            digito = Integer.parseInt(cedula.substring(i, i + 1)) * coeficientes[i];
            if (digito > 9) {
                digito -= 9;
            }
            suma += digito;
        }
        int modulo = suma % 10;
        int resultado = (modulo == 0) ? 0 : 10 - modulo;

        return resultado == verificador;
    }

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

    public void Guardar_Usuario_Archivo(Usuario u) {
        try {
            FileWriter fw = new FileWriter("usuarios.txt", true); 
            fw.write(u.aLineaTxt() + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo: " + e.getMessage());
        }
    }

    public void Sobrescribir_Todos_Los_Usuarios() {
        try {
            FileWriter fw = new FileWriter("usuarios.txt", false); 
            for (int i = 0; i < contadorUsuarios; i++) {
                fw.write(usuarios[i].aLineaTxt() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al sobrescribir el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
