# Importamos la librería tkinter para crear interfaces gráficas
import tkinter as tk
# Importamos messagebox para mostrar ventanas emergentes (alertas, errores, etc.)
from tkinter import messagebox


# =========================
# BASE DE DATOS SIMULADA
# =========================
# Diccionario que almacena usuarios y contraseñas
UsuariosRegistrados = {
    "Admin123": "12345",
    "Invitado01": "0000"
}

# Nuevo diccionario para almacenar los datos extra de cada usuario
DatosPersonales = {}


# =========================
# VALIDACIÓN DE DATOS
# =========================
def ValidarDato(DatoIngresado):
    """
    Valida que el dato ingresado (usuario) solo contenga letras y números.
    """
    if DatoIngresado.isalnum():
        return True
    return False

def ValidarCedula(Cedula):
    """
    Valida que la cédula tenga exactamente 10 dígitos y sean solo números.
    """
    if Cedula.isdigit() and len(Cedula) == 10:
        return True
    return False

def ValidarEdad(Edad):
    """
    Valida que la edad sea un número y mayor a 0.
    """
    if Edad.isdigit() and int(Edad) > 15:
        return True
    return False


# =========================
# VALIDACIÓN DE CREDENCIALES
# =========================
def ValidarCredenciales(Usuario, Contrasena):
    """
    Verifica si el usuario existe y si la contraseña coincide.
    """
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
    U_new = EntradaU.get()
    C_new = EntradaC.get()
    
    if ValidarDato(U_new):
        if U_new in UsuariosRegistrados:
            messagebox.showwarning("Intente de nuevo", "El nombre de usuario ya está en uso.")
        else:
            if len(C_new.strip()) > 0:
                UsuariosRegistrados[U_new] = C_new
                messagebox.showinfo("Éxito", "Usuario registrado con éxito.")
                VentanaActual.destroy()
            else:
                messagebox.showerror("Error", "La contraseña no puede estar vacía.")
    else:
        messagebox.showerror("Error", "El usuario solo debe contener letras y números, sin espacios.")


# =========================
# INICIO DE SESIÓN
# =========================
def IniciarSesion(EntradaU, EntradaC, VentanaActual):
    """
    Permite al usuario iniciar sesión si las credenciales son correctas.
    """
    Usuario = EntradaU.get()
    Contrasena = EntradaC.get()
    
    if ValidarDato(Usuario) and len(Contrasena.strip()) > 0:
        if ValidarCredenciales(Usuario, Contrasena):
            messagebox.showinfo("Acceso Exitoso", f"Bienvenido al sistema, {Usuario}")
            # Cerramos la ventana de login
            VentanaActual.destroy()
            # ABRIMOS EL PANEL DEL USUARIO LOGUEADO
            MostrarPanelUsuario(Usuario)
        else:
            messagebox.showerror("Acceso Denegado", "Credenciales incorrectas.")
    else:
        messagebox.showerror("Error", "Formato de datos inválido o campos vacíos.")


# =========================
# GESTIÓN DE DATOS (GUARDAR Y VER)
# =========================
def GuardarDatosActualizados(UsuarioActual, EntradaCed, EntradaDir, EntradaEdad, VentanaActual):
    """
    Guarda la cédula, dirección y edad validando la información.
    """
    Cedula = EntradaCed.get()
    Direccion = EntradaDir.get()
    Edad = EntradaEdad.get()

    # Validar Cédula
    if not ValidarCedula(Cedula):
        messagebox.showerror("Error", "La cédula debe contener 10 dígitos numéricos.")
        return

    # Validar Dirección
    if len(Direccion.strip()) == 0:
        messagebox.showerror("Error", "La dirección no puede estar vacía.")
        return

    # Validar Edad
    if not ValidarEdad(Edad):
        messagebox.showerror("Error", "La edad debe ser >15.")
        return

    # Guardar en el diccionario de datos personales vinculados al usuario actual
    DatosPersonales[UsuarioActual] = {
        "cedula": Cedula,
        "direccion": Direccion,
        "edad": Edad
    }
    
    messagebox.showinfo("Éxito", "Datos actualizados correctamente.")
    VentanaActual.destroy()


# =========================
# VENTANAS SECUNDARIAS
# =========================
def MostrarVentanaRegistro():
    VentanaReg = tk.Toplevel()
    VentanaReg.title("Registrar")
    VentanaReg.geometry("350x250")
    
    tk.Label(VentanaReg, text="Nuevo Usuario:", font=("Times New Roman", 12)).pack(pady=5)
    CajaUsuario = tk.Entry(VentanaReg, font=("Times New Roman", 12))
    CajaUsuario.pack(pady=5)
    
    tk.Label(VentanaReg, text="Crea una contraseña:", font=("Times New Roman", 12)).pack(pady=5)
    CajaContrasena = tk.Entry(VentanaReg, show="*", font=("Times New Roman", 12))
    CajaContrasena.pack(pady=5)
    
    tk.Button(
        VentanaReg,
        text="Guardar Registro",
        font=("Times New Roman", 12),
        command=lambda: RegistrarUsuario(CajaUsuario, CajaContrasena, VentanaReg)
    ).pack(pady=15)


def MostrarVentanaLogin():
    VentanaLog = tk.Toplevel()
    VentanaLog.title("Iniciar Sesión")
    VentanaLog.geometry("350x250")
    
    tk.Label(VentanaLog, text="Ingresa tu usuario:", font=("Times New Roman", 12)).pack(pady=5)
    CajaUsuario = tk.Entry(VentanaLog, font=("Times New Roman", 12))
    CajaUsuario.pack(pady=5)
    
    tk.Label(VentanaLog, text="Ingresa tu contraseña:", font=("Times New Roman", 12)).pack(pady=5)
    CajaContrasena = tk.Entry(VentanaLog, show="*", font=("Times New Roman", 12))
    CajaContrasena.pack(pady=5)
    
    tk.Button(
        VentanaLog,
        text="Entrar al Sistema",
        font=("Times New Roman", 12),
        command=lambda: IniciarSesion(CajaUsuario, CajaContrasena, VentanaLog)
    ).pack(pady=15)


# =========================
# PANEL DE USUARIO (SOLO ACCESIBLE CON SESIÓN INICIADA)
# =========================
def MostrarPanelUsuario(UsuarioActual):
    """
    Ventana que simula una sesión activa. Aquí el usuario puede gestionar sus datos.
    """
    Panel = tk.Toplevel()
    Panel.title(f"Sesión de {UsuarioActual}")
    Panel.geometry("300x350")
    
    tk.Label(
        Panel,
        text=f"--- Usuario: {UsuarioActual} ---",
        font=("Times New Roman", 14, "bold")
    ).pack(pady=20)
    
    tk.Button(
        Panel,
        text="1. Actualizar mis datos",
        width=20,
        font=("Times New Roman", 12),
        command=lambda: MostrarVentanaActualizar(UsuarioActual)
    ).pack(pady=10)
    
    tk.Button(
        Panel,
        text="2. Ver mis datos",
        width=20,
        font=("Times New Roman", 12),
        command=lambda: MostrarVentanaVerDatos(UsuarioActual)
    ).pack(pady=10)
    
    tk.Button(
        Panel,
        text="3. Cerrar sesión",
        width=20,
        font=("Times New Roman", 12),
        command=Panel.destroy
    ).pack(pady=10)


def MostrarVentanaActualizar(UsuarioActual):
    """
    Crea una ventana para pedir cédula, dirección y edad del usuario que ya inició sesión.
    """
    VentanaAct = tk.Toplevel()
    VentanaAct.title("Actualizar Datos")
    VentanaAct.geometry("350x350") 
    
    tk.Label(VentanaAct, text=f"Actualizando datos de: {UsuarioActual}", font=("Times New Roman", 14,"bold")).pack(pady=10)

    # Campo Cédula
    tk.Label(VentanaAct, text="Número de cédula:", font=("Times New Roman", 12)).pack(pady=5)
    CajaCedula = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaCedula.pack(pady=5)

    # Campo Dirección
    tk.Label(VentanaAct, text="Dirección:", font=("Times New Roman", 12)).pack(pady=5)
    CajaDireccion = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaDireccion.pack(pady=5)

    # Campo Edad
    tk.Label(VentanaAct, text="Edad:", font=("Times New Roman", 12)).pack(pady=5)
    CajaEdad = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaEdad.pack(pady=5)

    # Botón Guardar
    tk.Button(
        VentanaAct,
        text="Guardar cambios",
        font=("Times New Roman", 12),
        command=lambda: GuardarDatosActualizados(UsuarioActual, CajaCedula, CajaDireccion, CajaEdad, VentanaAct)
    ).pack(pady=15)


def MostrarVentanaVerDatos(UsuarioActual):
    """
    Muestra los datos guardados del usuario. Si no tiene, le avisa.
    """
    # Primero verificamos si el usuario ha guardado datos antes
    if UsuarioActual not in DatosPersonales:
        messagebox.showinfo("Aviso", "Aún no has actualizado tus datos personales.")
        return

    # Si sí tiene datos, abrimos la ventana para mostrarlos
    VentanaVer = tk.Toplevel()
    VentanaVer.title("Mis Datos")
    VentanaVer.geometry("300x250")
    
    Datos = DatosPersonales[UsuarioActual]
    
    tk.Label(VentanaVer, text="Datos Personales", font=("Times New Roman", 14, "bold")).pack(pady=15)
    
    # Mostramos la información
    tk.Label(VentanaVer, text=f"Cédula: {Datos['cedula']}", font=("Times New Roman", 12)).pack(pady=5)
    tk.Label(VentanaVer, text=f"Dirección: {Datos['direccion']}", font=("Times New Roman", 12)).pack(pady=5)
    tk.Label(VentanaVer, text=f"Edad: {Datos['edad']} años", font=("Times New Roman", 12)).pack(pady=5)
    
    tk.Button(VentanaVer, text="Cerrar", font=("Times New Roman", 12), command=VentanaVer.destroy).pack(pady=15)


# =========================
# PROGRAMA PRINCIPAL
# =========================
def IniciarPrograma():
    VentanaPrincipal = tk.Tk()
    VentanaPrincipal.title("Sistema de Acceso")
    VentanaPrincipal.geometry("300x250") 
    
    tk.Label(
        VentanaPrincipal,
        text="--- Bienvenido ---",
        font=("Times New Roman", 14, "bold")
    ).pack(pady=20)
    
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
    
    VentanaPrincipal.mainloop()


# =========================
# PUNTO DE ENTRADA
# =========================
if __name__ == "__main__":
    IniciarPrograma()
