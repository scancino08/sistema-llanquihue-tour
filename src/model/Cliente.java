package model;

public class Cliente extends Persona {

    private String nacionalidad;
    private int cantidadReservas;

    public Cliente(String rut, String nombre, String apellido, String telefono, String correo,
                   Direccion direccion, String nacionalidad, int cantidadReservas) {
        super(rut, nombre, apellido, telefono, correo, direccion);
        this.nacionalidad = nacionalidad;
        this.cantidadReservas = cantidadReservas;
    }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public int getCantidadReservas() { return cantidadReservas; }
    public void setCantidadReservas(int cantidadReservas) { this.cantidadReservas = cantidadReservas; }

    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + getRut() + '\'' +
                ", nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", cantidadReservas=" + cantidadReservas +
                ", telefono='" + getTelefono() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", direccion=" + getDireccion() +
                '}';
    }
}
