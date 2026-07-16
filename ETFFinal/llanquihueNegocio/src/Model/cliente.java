package Model;
// Clase Abstracta y Padre con sus atributos
public abstract class cliente {
protected String Identification;
protected String Name;
protected String Languaje;

    public cliente(String identification, String name, String languaje) {
        Identification = identification;
        Name = name;
        Languaje = languaje;
    }

    public cliente() {


    }
}
