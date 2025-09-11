package mx.edu.uttt.appestructuradatos;
import javax.swing.*;
import javax.swing.JOptionPane;
public class App {
    public static void main(String[] args) {
        iniciar();

    }

    public static void iniciar() {

        String opcion = "";
        boolean sentinel = true;


        do {
            opcion = JOptionPane.showInputDialog(Menus.obtenerMenuPrincipal());

            switch (opcion) {
                case "1":
                    arreglos();
                    break;
                case "2":
                    JOptionPane.showInputDialog(null, "Opcion 2");
                    break;
                case "3":
                    JOptionPane.showInputDialog(null, "Opcion 3");
                    break;
                case "4":
                    JOptionPane.showInputDialog(null, "Opcion 4");
                    break;
                case "5":
                    JOptionPane.showInputDialog(null, "Opcion 5");
                    break;
                case "6":
                    JOptionPane.showInputDialog(null, "I'II be back");
                    sentinel = false;
                    break;


                default:
                    JOptionPane.showInputDialog(null, "Opcion no valida");
            }

        } while (sentinel);

    }

    public static void arreglos() {
        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(Menus.obtenerMenuArreglos());

            switch (opcion) {
                case "1":
                    JOptionPane.showInputDialog(null, "Vectores");
                    break;
                case "2":
                    JOptionPane.showInputDialog(null, "Matrices");
                    break;
                case "3":
                    JOptionPane.showInputDialog(null, "Gracias por utilzar  los arreglos");
                    sentinel = true;
                    break;

                default:
                    JOptionPane.showInputDialog(null, "Opcion no valida");
            }
        }while (sentinel);



    }
}
