package Model;

public class HojadeEntradadeServicio extends cliente implements registroServicio {

private String Hes;

    public HojadeEntradadeServicio(String identification, String name, String languaje, String hes) {
        super(identification, name, languaje);
        Hes = hes;
    }

    public HojadeEntradadeServicio(String hes) {
        Hes = hes;
    }

    public String getHes() {
        return Hes;
    }

    public void setHes(String hes) {
        Hes = hes;
    }
    @Override
    public String mostrarDatos() {
        return
                        "Identificacion: " + Identification +
                        "\nName: " + Name +
                        "\nLanguaje: " + Languaje +
                        "\nHoja de entrada de Servicios: " + Hes;



    }


}
