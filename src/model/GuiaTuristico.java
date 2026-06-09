package model;

public class GuiaTuristico extends Empleado {

    private String idioma;
    private String especialidad;

    public GuiaTuristico(String rut, String nombre, String apellido, String telefono, String correo,
                         Direccion direccion, double salario, String fechaContrato,
                         String idioma, String especialidad) {
        super(rut, nombre, apellido, telefono, correo, direccion, "Guía Turístico", salario, fechaContrato);
        this.idioma = idioma;
        this.especialidad = especialidad;
    }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return "GuiaTuristico{" +
                "rut='" + getRut() + '\'' +
                ", nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", idioma='" + idioma + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", salario=" + getSalario() +
                ", fechaContrato='" + getFechaContrato() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", direccion=" + getDireccion() +
                '}';
    }
}
