package Model;

public class ordendeCompra extends cliente implements registroServicio{
    private String ordenDeCompra;

    public ordendeCompra(String identification, String name, String languaje, String ordenDeCompra) {
        super(identification, name, languaje);
        this.ordenDeCompra = ordenDeCompra;
    }

    public ordendeCompra(String ordenDeCompra) {
        this.ordenDeCompra = ordenDeCompra;
    }

    public String getOrdenDeCompra() {
        return ordenDeCompra;
    }

    public void setOrdenDeCompra(String ordenDeCompra) {
        this.ordenDeCompra = ordenDeCompra;
    }
    @Override
    public String mostrarDatos () {
       return
                        "Identificacion: " + Identification +
                        "\nName: " + Name +
                        "\nLanguaje: " + Languaje +
                        "\nOrden de Compra: " + ordenDeCompra;



    }
}

