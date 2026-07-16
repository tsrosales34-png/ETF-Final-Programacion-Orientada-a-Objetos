package App;
import Data.GestionNegocio;
import Model.*;
import javax.swing.JOptionPane; // libreria que permite generar interfaz grafica Simple
public class main {

    public static void main(String[] args) {

        GestionNegocio gestion = new GestionNegocio();
        String Menu = " Registro Negocio LLanquihue Tour \n1 Registrar Cliente y Medio de Pago \n2 Registrar Orden de Compra \n3 Registrar Hoja de Entrada de Servicio \n4 Registrar Producto / Servicio  \n5 Mostrar Servicio \n6 Guardar Archivo \n7 Salir ";

        while (true) { // Bucle que me permite recorrer con metodo Switch Case

            String op = JOptionPane.showInputDialog(Menu);
            if (op == null || op.equals("7")) break;
            switch (op) {
                case "1":
                    String id = JOptionPane.showInputDialog("Identificacion del Cliente");
                    String nombre = JOptionPane.showInputDialog("Nombre del Cliente");
                    String Languaje = JOptionPane.showInputDialog("Idioma del Cliente");
                    String efectivo = JOptionPane.showInputDialog("Medio de Pago");
                    int Tarjeta = Integer.parseInt(JOptionPane.showInputDialog("Numero de Tarjeta"));
                    medioDepago pago = new medioDepago(id, nombre, Languaje, efectivo, Tarjeta);
                    gestion.agregarServicio(pago);
                    JOptionPane.showMessageDialog(null, "Cliente Registrado");

                    break;
                case "2":


                    String orden = JOptionPane.showInputDialog("Número de Orden de Compra");
                    ordendeCompra compra = new ordendeCompra(orden);
                    gestion.agregarServicio(compra);
                    JOptionPane.showMessageDialog(null, "Orden registrada");
                    break;


                case "3":

                    String detalle = JOptionPane.showInputDialog("Detalle Hoja de Entrada de Servicio");
                    HojadeEntradadeServicio hoja = new HojadeEntradadeServicio(detalle);
                    gestion.agregarServicio(hoja);
                    JOptionPane.showMessageDialog(null, "Hoja de entrada registrada");
                    break;


                case "4":

                    String producto = JOptionPane.showInputDialog("Ingrese Producto / Servicio");
                    Productos_Servicios productoServicio = new Productos_Servicios(producto);
                    gestion.agregarServicio(productoServicio);
                    JOptionPane.showMessageDialog(null, "Producto / Servicio registrado");

                    break;


                case "5":

                    gestion.mostrarServicios();

                    break;


                case "6":

                    gestion.guardarArchivo();
                    JOptionPane.showMessageDialog(null, "Archivo guardado correctamente");
                    break;





            }


        }

    }
}




