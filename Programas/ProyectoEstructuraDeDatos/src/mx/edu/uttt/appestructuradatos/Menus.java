package mx.edu.uttt.appestructuradatos;

public class Menus {

    public static String obtenerMenuPrincipal(){
        String menu = "===== MENU PRINCIPAL =====" +
                "\n1) Arreglo" +
                "\n2)Recursividad" +
                "\n3)Listas Enlazadas" +
                "\n4)Pilas y Colas" +
                "\n5)Arboles Binaros" +
                "\n6)Salir" +
                "\nElegir opcion";

        return menu;

    }

    public static String obtenerMenuArreglos(){
        return  "===== MENUS ARREGLOS\n" +
                "1)Vectores\n" +
                "2)Matrices\n" +
                "3)Regresar\n" +
                "Elegir Opcion:";
    }
}
