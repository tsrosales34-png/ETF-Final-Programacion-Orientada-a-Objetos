package Model;

public class Productos_Servicios extends cliente implements registroServicio {

private String producto_Servicio;

    public Productos_Servicios(String identification, String name, String languaje, String producto_Servicio) {
        super(identification, name, languaje);
        this.producto_Servicio = producto_Servicio;
    }

    public Productos_Servicios(String producto_Servicio) {
        this.producto_Servicio = producto_Servicio;
    }

    public String getProducto_Servicio() {
        return producto_Servicio;
    }

    public void setProducto_Servicio(String producto_Servicio) {
        this.producto_Servicio = producto_Servicio;
    }

    @Override
    public String mostrarDatos() {
        return
                        "Identificacion: " + Identification +
                        "\nName: " + Name +
                        "\nLanguaje: " + Languaje +
                        "\nProdUctos o Servicios: " + producto_Servicio;




    }

}
