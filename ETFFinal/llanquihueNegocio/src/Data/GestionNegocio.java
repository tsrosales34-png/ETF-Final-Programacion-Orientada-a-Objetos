package Data;
// librerias importadas a utilizar
import Model.*;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class GestionNegocio {
// colecciones con su.add
    private ArrayList<registroServicio> lista = new ArrayList<>();


    public void agregarServicio(registroServicio servicio) {

        lista.add(servicio);

    }


// bucle for Edge para recorrer los datos y mostrarlos con instanceof
    public void mostrarServicios() {


        for (registroServicio r : lista) {

            if (r instanceof medioDepago) {

                System.out.println("Medio de Pago");


            } else if (r instanceof ordendeCompra) {

                System.out.println("Mostrar Servicios");


            } else if (r instanceof HojadeEntradadeServicio) {

                System.out.println("Hoja de Entrada de Servicios");


            } else if (r instanceof Productos_Servicios) {

                System.out.println("Producto / Servicio");

            }


            System.out.println(r.mostrarDatos());
            System.out.println("---------------------");




        }


    }


// este metodo permite guardar los datos de los clientes
    public void guardarArchivo() {


        try { // try catch para ver si hay algun error en el guardado del .txt


            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("archivo.txt")
            );


            for (registroServicio r : lista) {

                if (r instanceof medioDepago) {

                    bw.write("Medio de Pago");
                    bw.newLine();


                } else if (r instanceof ordendeCompra) {

                    bw.write("Orden de Compra");
                    bw.newLine();


                } else if (r instanceof HojadeEntradadeServicio) {

                    bw.write("Hoja de Entrada de Servicio");
                    bw.newLine();


                } else if (r instanceof Productos_Servicios) {

                    bw.write("producto Servicio");

                }

            bw.newLine();
            bw.write(r.mostrarDatos());
            bw.newLine();
            bw.newLine();

            }


            bw.close();


            System.out.println("Archivo guardado correctamente");


        } catch (IOException e) {


            System.out.println("Error al guardar archivo");


        }


    }


    public ArrayList<registroServicio> getLista() {

        return lista;

    }


}