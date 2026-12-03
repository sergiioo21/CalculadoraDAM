public class Calculadora {

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        System.out.println("Resultado suma: " + sumar(4, 6));
        System.out.println("Resultado resta: " + restar(10, 4));
    }
}
