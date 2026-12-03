public class Calculadora {

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    // TODO borrar: división mal hecha a propósito para la práctica
    public static int dividir(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Bienvenido a la calculadora - Calculadora de Sergio Alonso");
        System.out.println("Resultado suma: " + sumar(4, 6));
        System.out.println("Resultado resta: " + restar(10, 4));
        System.out.println("Resultado multiplicación: " + multiplicar(3, 5));
        System.out.println("Resultado división (errónea): " + dividir(10, 2));
    }
}
