# Sistema Llanquihue Tour

## Descripción

Sistema orientado a objetos desarrollado en Java que representa las entidades clave de la agencia de turismo **Llanquihue Tour**, ubicada en la comuna de Llanquihue, Región de Los Lagos.

El sistema permite registrar y gestionar la información de clientes, empleados y guías turísticos, aplicando principios de Programación Orientada a Objetos: encapsulamiento, herencia, composición y reutilización de clases.

---

## Estructura del proyecto

```
llanquihue-tour/
└── src/
    ├── model/
    │   ├── Direccion.java        → Clase de composición (dirección postal)
    │   ├── Persona.java          → Clase base con atributos comunes
    │   ├── Cliente.java          → Extiende Persona; representa a un cliente
    │   ├── Empleado.java         → Extiende Persona; representa a un empleado
    │   └── GuiaTuristico.java    → Extiende Empleado; especialización del guía
    └── app/
        └── Main.java             → Clase principal; ejecuta y prueba el sistema
```

---

## Clases implementadas y relaciones

| Clase | Tipo | Descripción |
|---|---|---|
| `Direccion` | Composición | Contiene calle, número, ciudad y región |
| `Persona` | Base | Atributos comunes: RUT, nombre, teléfono, correo, dirección |
| `Cliente` | Hereda `Persona` | Agrega nacionalidad y cantidad de reservas |
| `Empleado` | Hereda `Persona` | Agrega cargo, salario y fecha de contrato |
| `GuiaTuristico` | Hereda `Empleado` | Agrega idioma y especialidad turística |

**Composición:** `Persona` contiene un objeto `Direccion` como atributo.  
**Herencia:** `Cliente` y `Empleado` extienden `Persona`; `GuiaTuristico` extiende `Empleado`.

---

## Instrucciones para compilar y ejecutar

### Requisitos previos

- Java JDK 11 o superior instalado
- IntelliJ IDEA (recomendado) o cualquier IDE compatible con Java

### Opción A – Desde IntelliJ IDEA

1. Abre IntelliJ IDEA y selecciona **File > Open**.
2. Selecciona la carpeta `llanquihue-tour`.
3. Verifica que la carpeta `src` esté marcada como **Sources Root** (clic derecho > Mark Directory as > Sources Root).
4. Abre el archivo `src/app/Main.java`.
5. Haz clic en el botón ▶ (Run) o presiona `Shift + F10`.

### Opción B – Desde la terminal

```bash
# Desde la raíz del proyecto
javac -d out src/model/Direccion.java src/model/Persona.java src/model/Cliente.java src/model/Empleado.java src/model/GuiaTuristico.java src/app/Main.java

java -cp out app.Main
```

### Salida esperada en consola

```
===========================================
   SISTEMA LLANQUIHUE TOUR - INICIO
===========================================

>>> CLIENTES REGISTRADOS <<<

Cliente{rut='12.345.678-9', nombre='Valentina Rojas', nacionalidad='Chilena', cantidadReservas=3, ...}

Cliente{rut='98.765.432-1', nombre='James Miller', nacionalidad='Estadounidense', cantidadReservas=1, ...}

>>> PERSONAL DE LA AGENCIA <<<

Empleado{rut='11.222.333-4', nombre='Catalina Vargas', cargo='Coordinadora de Operaciones', ...}

GuiaTuristico{rut='22.333.444-5', nombre='Rodrigo Soto', idioma='Español / Inglés', especialidad='Rutas lacustres y gastronomía local', ...}

===========================================
   SISTEMA INICIALIZADO CORRECTAMENTE
===========================================
```

---

## Autor

| Campo | Detalle |
|---|---|
| Nombre | _Soledad Cancino_ |
| Asignatura | Desarrollo Orientado a Objetos I |
| Institución | Duoc UC |
