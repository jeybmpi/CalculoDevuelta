import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n\n\nPrograma para realizar cálculos de la Ecuacción Lineal");

        // declarar objeto para leer datos por consola
        Scanner lector = new Scanner(System.in);

        // declarar de variables
        double x1, y1, x2, y2;

        // leer los datos de entrada
        System.out.println("Coordenados del primer punto:");
        System.out.print("x?");
        x1 = lector.nextDouble();
        System.out.print("y?");
        y1 = lector.nextDouble();

        System.out.println("Coordenados del segundo punto:");
        System.out.print("x?");
        x2 = lector.nextDouble();
        System.out.print("y?");
        y2 = lector.nextDouble();

        // proceso
        double distancia = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
        double m = (y2 - y1) / (x2 - x1);
        double b = y2 - m * x2;
        String ecuacion = "y = " + m + " x";
if (b < 0) {
ecuacion += b;
}
else{
ecuacion += " + " + b;
}

        // salidas
        System.out.println("La distancia entre los puntos es: " + distancia);
        System.out.println("La ecuación de la recta es: " + ecuacion);

    }
}