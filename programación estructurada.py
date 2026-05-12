# Importamos la librería tkinter para crear interfaces gráficas
import tkinter as tk
# Importamos messagebox para mostrar ventanas emergentes (alertas, errores, etc.)
from tkinter import messagebox


# =========================
# BASE DE DATOS SIMULADA
# =========================
# Diccionario que almacena usuarios y contraseñas (simula una base de datos local)
UsuariosRegistrados = {
    "Admin123": "12345",
    "Invitado01": "0000"
}


# ==========================
# VALIDACIÓN DE DATOS
# ==========================
def ValidarDato(DatoIngresado):
    """
    Valida que el dato ingresado (usuario) solo contenga letras y números.
    No permite espacios ni caracteres especiales.
    """
    # isalnum() devuelve True si todos los caracteres son alfanuméricos
    if DatoIngresado.isalnum():
        return True
    return False


# =========================
# VALIDACIÓN DE CREDENCIALES
# =========================
def ValidarCredenciales(Usuario, Contrasena):
    """
    Verifica si el usuario existe y si la contraseña coincide.
    """
    # Se valida que el usuario exista en el diccionario
    # y que su contraseña sea la correcta
    if Usuario in UsuariosRegistrados and UsuariosRegistrados[Usuario] == Contrasena:
        return True
    return False


# =========================
# REGISTRO DE USUARIO
# =========================
def RegistrarUsuario(EntradaU, EntradaC, VentanaActual):
    """
    Registra un nuevo usuario en el sistema.
    """
    # Obtenemos los datos ingresados en los campos de texto
    U_new = EntradaU.get()
    C_new = EntradaC.get()
    
    # Validamos que el usuario tenga formato correcto
    if ValidarDato(U_new):
        
        # Verificamos si el usuario ya existe
        if U_new in UsuariosRegistrados:
            messagebox.showwarning("Intente de nuevo", "El nombre de usuario ya está en uso.")
        
        else:
            # Validamos que la contraseña no esté vacía
            if len(C_new.strip()) > 0:
                
                # Guardamos el nuevo usuario en el diccionario
                UsuariosRegistrados[U_new] = C_new
                
                # Mostramos mensaje de éxito
                messagebox.showinfo("Éxito", "Usuario registrado con éxito.")
                
                # Cerramos la ventana de registro
                VentanaActual.destroy()
            
            else:
                # Error si la contraseña está vacía
                messagebox.showerror("Error", "La contraseña no puede estar vacía.")
    
    else:
        # Error si el usuario tiene caracteres inválidos
        messagebox.showerror("Error", "El usuario solo debe contener letras y números, sin espacios.")


# =========================
# INICIO DE SESIÓN
# =========================
def IniciarSesion(EntradaU, EntradaC, VentanaActual):
    """
    Permite al usuario iniciar sesión si las credenciales son correctas.
    """
    # Obtenemos los datos ingresados
    Usuario = EntradaU.get()
    Contrasena = EntradaC.get()
    
    # Validamos formato del usuario y que la contraseña no esté vacía
    if ValidarDato(Usuario) and len(Contrasena.strip()) > 0:
        
        # Validamos credenciales contra la "base de datos"
        if ValidarCredenciales(Usuario, Contrasena):
            
            # Acceso correcto
            messagebox.showinfo("Acceso Exitoso", f"Bienvenido al sistema, {Usuario}")
            
            # Cerramos la ventana de login
            VentanaActual.destroy()
        
        else:
            # Credenciales incorrectas
            messagebox.showerror("Acceso Denegado", "Credenciales incorrectas.")
    
    else:
        # Error en formato o campos vacíos
        messagebox.showerror("Error", "Formato de datos inválido o campos vacíos.")


# =========================
# VENTANA DE REGISTRO
# =========================
def MostrarVentanaRegistro():
    """
    Crea una ventana secundaria para registrar nuevos usuarios.
    """
    # Toplevel crea una nueva ventana independiente de la principal
    VentanaReg = tk.Toplevel()
    VentanaReg.title("Registrar")
    VentanaReg.geometry("350x250")
    
    # Etiqueta y campo para usuario
    tk.Label(VentanaReg, text="Nuevo Usuario:", font=("Times New Roman", 12)).pack(pady=5)
    CajaUsuario = tk.Entry(VentanaReg, font=("Times New Roman", 12))
    CajaUsuario.pack(pady=5)
    
    # Etiqueta y campo para contraseña (oculta con *)
    tk.Label(VentanaReg, text="Crea una contraseña:", font=("Times New Roman", 12)).pack(pady=5)
    CajaContrasena = tk.Entry(VentanaReg, show="*", font=("Times New Roman", 12))
    CajaContrasena.pack(pady=5)
    
    # Botón para guardar el registro
    tk.Button(
        VentanaReg,
        text="Guardar Registro",
        font=("Times New Roman", 12),
        command=lambda: RegistrarUsuario(CajaUsuario, CajaContrasena, VentanaReg)
    ).pack(pady=15)


# =========================
# VENTANA DE LOGIN
# =========================
def MostrarVentanaLogin():
    """
    Crea una ventana para iniciar sesión.
    """
    VentanaLog = tk.Toplevel()
    VentanaLog.title("Iniciar Sesión")
    VentanaLog.geometry("350x250")
    
    # Campo usuario
    tk.Label(VentanaLog, text="Ingresa tu usuario:", font=("Times New Roman", 12)).pack(pady=5)
    CajaUsuario = tk.Entry(VentanaLog, font=("Times New Roman", 12))
    CajaUsuario.pack(pady=5)
    
    # Campo contraseña
    tk.Label(VentanaLog, text="Ingresa tu contraseña:", font=("Times New Roman", 12)).pack(pady=5)
    CajaContrasena = tk.Entry(VentanaLog, show="*", font=("Times New Roman", 12))
    CajaContrasena.pack(pady=5)
    
    # Botón para iniciar sesión
    tk.Button(
        VentanaLog,
        text="Entrar al Sistema",
        font=("Times New Roman", 12),
        command=lambda: IniciarSesion(CajaUsuario, CajaContrasena, VentanaLog)
    ).pack(pady=15)


# =========================
# PROGRAMA PRINCIPAL
# =========================
def IniciarPrograma():
    """
    Inicializa la ventana principal del sistema.
    """
    # Tk() crea la ventana raíz (principal)
    VentanaPrincipal = tk.Tk()
    VentanaPrincipal.title("Sistema de Acceso")
    VentanaPrincipal.geometry("300x300")
    
    # Título
    tk.Label(
        VentanaPrincipal,
        text="--- Bienvenido ---",
        font=("Times New Roman", 14, "bold")
    ).pack(pady=20)
    
    # Botones del menú principal
    tk.Button(
        VentanaPrincipal,
        text="1. Registrarse",
        width=20,
        font=("Times New Roman", 12),
        command=MostrarVentanaRegistro
    ).pack(pady=10)
    
    tk.Button(
        VentanaPrincipal,
        text="2. Iniciar sesión",
        width=20,
        font=("Times New Roman", 12),
        command=MostrarVentanaLogin
    ).pack(pady=10)
    
    tk.Button(
        VentanaPrincipal,
        text="3. Salir",
        width=20,
        font=("Times New Roman", 12),
        command=VentanaPrincipal.destroy
    ).pack(pady=10)
    
    # Bucle principal de la interfaz (event loop)
    VentanaPrincipal.mainloop()


# =========================
# PUNTO DE ENTRADA
# =========================
# Este bloque asegura que el programa solo se ejecute si este archivo es el principal
if __name__ == "__main__":
    IniciarPrograma()
