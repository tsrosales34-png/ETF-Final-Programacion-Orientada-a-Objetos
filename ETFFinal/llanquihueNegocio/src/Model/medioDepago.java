package Model;
// Clase medio de pago con sus Propios Atributos
public class medioDepago extends cliente implements registroServicio {

    private String Efectivo;
    private int Tarjeta;

    public medioDepago(String identification, String name, String languaje, String efectivo, int tarjeta) {
        super(identification, name, languaje);
        Efectivo = efectivo;
        Tarjeta = tarjeta;
    }

    public medioDepago(String efectivo, int tarjeta) {
        Efectivo = efectivo;
        Tarjeta = tarjeta;
    }

    public String getEfectivo() {
        return Efectivo;
    }

    public void setEfectivo(String efectivo) {
        Efectivo = efectivo;
    }

    public int getTarjeta() {
        return Tarjeta;
    }

    public void setTarjeta(int tarjeta) {
        Tarjeta = tarjeta;
    }
    // Sobreescritura que genera el poliformosimo
    @Override
    public String mostrarDatos() {
        return
                "Identificacion: " + Identification +
                        "\nName: " + Name +
                        "\nLanguaje: " + Languaje +
                        "\nEfectivo: " + Efectivo +
                        "\nTarjeta: " + Tarjeta;


    }

}