# Importamos librerías
import tkinter as tk
from tkinter import messagebox
import re

# =========================
# BASE DE DATOS SIMULADA
# =========================
UsuariosRegistrados = {}
DatosPersonales = {}

# =========================
# VALIDACIÓN DE DATOS
# =========================
def ValidarDato(DatoIngresado):

    if len(DatoIngresado.strip()) == 0:
        return "El usuario no puede estar vacío."

    if " " in DatoIngresado:
        return "El usuario debe tener entre 3 y 12 caracteres, sin espacion y solo letras/numeros."

    if len(DatoIngresado) < 3 or len(DatoIngresado) > 12:
        return "El usuario debe tener entre 3 y 12 caracteres."

    if not re.fullmatch(r"[A-Za-z0-9]+", DatoIngresado):
        return "El usuario solo puede contener letras y números."

    return True


def ValidarContrasena(Contrasena):

    if len(Contrasena.strip()) == 0:
        return "La contraseña no puede contener espacios."

    if " " in Contrasena:
        return "La contraseña no puede contener espacios."

    if len(Contrasena) < 8 or len(Contrasena) > 12:
        return "La contraseña debe tener entre 8 y 12 caracteres."

    return True


def ValidarCedula(Cedula):

    if len(Cedula.strip()) == 0:
        return "La cédula no puede estar vacía."

    if not Cedula.isdigit():
        return "La cédula solo debe contener números."

    if len(Cedula) != 10:
        return "La cédula debe contener exactamente 10 números."

    return True


def ValidarEdad(Edad):

    if len(Edad.strip()) == 0:
        return "La edad no puede estar vacía."

    if not Edad.isdigit():
        return "La edad solo debe contener números."

    EdadNum = int(Edad)

    if EdadNum < 18 or EdadNum > 65:
        return "La edad debe estar entre 18 y 65 años."

    return True


# =========================
# VALIDACIÓN DE CREDENCIALES
# =========================
def ValidarCredenciales(Usuario, Contrasena):

    if Usuario in UsuariosRegistrados and UsuariosRegistrados[Usuario] == Contrasena:
        return True

    return False


# =========================
# REGISTRO DE USUARIO
# =========================
def RegistrarUsuario(EntradaU, EntradaC, VentanaActual):

    U_new = EntradaU.get()
    C_new = EntradaC.get()

    ResultadoUsuario = ValidarDato(U_new)

    if ResultadoUsuario != True:
        messagebox.showerror("Error", ResultadoUsuario)
        return

    ResultadoContrasena = ValidarContrasena(C_new)

    if ResultadoContrasena != True:
        messagebox.showerror("Error", ResultadoContrasena)
        return

    if U_new in UsuariosRegistrados:
        messagebox.showwarning(
            "Error",
            "El usuario ya existe."
        )
        return

    if C_new in UsuariosRegistrados.values():
        messagebox.showwarning(
            "Error",
            "La contraseña ya está en uso."
        )
        return

    UsuariosRegistrados[U_new] = C_new

    messagebox.showinfo(
        "Éxito",
        "Usuario registrado correctamente."
    )

    VentanaActual.destroy()


# =========================
# INICIO DE SESIÓN
# =========================
def IniciarSesion(EntradaU, EntradaC, VentanaActual):

    Usuario = EntradaU.get()
    Contrasena = EntradaC.get()

    ResultadoUsuario = ValidarDato(Usuario)

    if ResultadoUsuario != True:
        messagebox.showerror("Error", ResultadoUsuario)
        return

    ResultadoContrasena = ValidarContrasena(Contrasena)

    if ResultadoContrasena != True:
        messagebox.showerror("Error", ResultadoContrasena)
        return

    if ValidarCredenciales(Usuario, Contrasena):

        messagebox.showinfo(
            "Acceso Exitoso",
            f"Bienvenido al sistema, {Usuario}"
        )

        VentanaActual.destroy()
        MostrarPanelUsuario(Usuario)

    else:

        messagebox.showerror(
            "Acceso Denegado",
            "Credenciales incorrectas."
        )


# =========================
# GUARDAR DATOS
# =========================
def GuardarDatosActualizados(
        UsuarioActual,
        EntradaCed,
        EntradaDir,
        EntradaEdad,
        VentanaActual):

    Cedula = EntradaCed.get()
    Direccion = EntradaDir.get()
    Edad = EntradaEdad.get()

    ResultadoCedula = ValidarCedula(Cedula)

    if ResultadoCedula != True:
        messagebox.showerror("Error", ResultadoCedula)
        return

    if len(Direccion.strip()) == 0:
        messagebox.showerror(
            "Error",
            "La dirección no puede estar vacía."
        )
        return

    ResultadoEdad = ValidarEdad(Edad)

    if ResultadoEdad != True:
        messagebox.showerror("Error", ResultadoEdad)
        return

    DatosPersonales[UsuarioActual] = {
        "cedula": Cedula,
        "direccion": Direccion,
        "edad": Edad
    }

    messagebox.showinfo(
        "Éxito",
        "Datos actualizados correctamente."
    )

    VentanaActual.destroy()


# =========================
# VENTANA REGISTRO
# =========================
def MostrarVentanaRegistro():

    VentanaReg = tk.Toplevel()
    VentanaReg.title("Registrar")
    VentanaReg.geometry("350x250")

    tk.Label(
        VentanaReg,
        text="Nuevo Usuario:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaUsuario = tk.Entry(
        VentanaReg,
        font=("Times New Roman", 12)
    )
    CajaUsuario.pack(pady=5)

    tk.Label(
        VentanaReg,
        text="Crea una contraseña:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaContrasena = tk.Entry(
        VentanaReg,
        show="*",
        font=("Times New Roman", 12)
    )
    CajaContrasena.pack(pady=5)

    tk.Button(
        VentanaReg,
        text="Guardar Registro",
        font=("Times New Roman", 12),
        command=lambda: RegistrarUsuario(
            CajaUsuario,
            CajaContrasena,
            VentanaReg
        )
    ).pack(pady=15)


# =========================
# VENTANA LOGIN
# =========================
def MostrarVentanaLogin():

    VentanaLog = tk.Toplevel()
    VentanaLog.title("Iniciar Sesión")
    VentanaLog.geometry("350x250")

    tk.Label(
        VentanaLog,
        text="Ingresa tu usuario:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaUsuario = tk.Entry(
        VentanaLog,
        font=("Times New Roman", 12)
    )
    CajaUsuario.pack(pady=5)

    tk.Label(
        VentanaLog,
        text="Ingresa tu contraseña:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaContrasena = tk.Entry(
        VentanaLog,
        show="*",
        font=("Times New Roman", 12)
    )
    CajaContrasena.pack(pady=5)

    tk.Button(
        VentanaLog,
        text="Entrar al Sistema",
        font=("Times New Roman", 12),
        command=lambda: IniciarSesion(
            CajaUsuario,
            CajaContrasena,
            VentanaLog
        )
    ).pack(pady=15)


# =========================
# PANEL USUARIO
# =========================
def MostrarPanelUsuario(UsuarioActual):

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


# =========================
# ACTUALIZAR DATOS
# =========================
def MostrarVentanaActualizar(UsuarioActual):

    VentanaAct = tk.Toplevel()
    VentanaAct.title("Actualizar Datos")
    VentanaAct.geometry("350x350")

    tk.Label(
        VentanaAct,
        text=f"Actualizando datos de: {UsuarioActual}",
        font=("Times New Roman", 14, "bold")
    ).pack(pady=10)

    tk.Label(
        VentanaAct,
        text="Número de cédula:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaCedula = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaCedula.pack(pady=5)

    tk.Label(
        VentanaAct,
        text="Dirección:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaDireccion = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaDireccion.pack(pady=5)

    tk.Label(
        VentanaAct,
        text="Edad:",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    CajaEdad = tk.Entry(VentanaAct, font=("Times New Roman", 12))
    CajaEdad.pack(pady=5)

    tk.Button(
        VentanaAct,
        text="Guardar cambios",
        font=("Times New Roman", 12),
        command=lambda: GuardarDatosActualizados(
            UsuarioActual,
            CajaCedula,
            CajaDireccion,
            CajaEdad,
            VentanaAct
        )
    ).pack(pady=15)


# =========================
# VER DATOS
# =========================
def MostrarVentanaVerDatos(UsuarioActual):

    if UsuarioActual not in DatosPersonales:
        messagebox.showinfo(
            "Aviso",
            "Aún no has actualizado tus datos personales."
        )
        return

    VentanaVer = tk.Toplevel()
    VentanaVer.title("Mis Datos")
    VentanaVer.geometry("300x250")

    Datos = DatosPersonales[UsuarioActual]

    tk.Label(
        VentanaVer,
        text="Datos Personales",
        font=("Times New Roman", 14, "bold")
    ).pack(pady=15)

    tk.Label(
        VentanaVer,
        text=f"Cédula: {Datos['cedula']}",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    tk.Label(
        VentanaVer,
        text=f"Dirección: {Datos['direccion']}",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    tk.Label(
        VentanaVer,
        text=f"Edad: {Datos['edad']} años",
        font=("Times New Roman", 12)
    ).pack(pady=5)

    tk.Button(
        VentanaVer,
        text="Cerrar",
        font=("Times New Roman", 12),
        command=VentanaVer.destroy
    ).pack(pady=15)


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
