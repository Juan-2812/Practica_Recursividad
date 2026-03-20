public static long factorialCola(int n, long acumulador) {
    if (n <= 1) {
        return acumulador;
    }
    return factorialCola(n - 1, acumulador * n);


}

void main(String[] args) {
    System.out.println("=== Factorial (Recursión de Cola) ===");

    System.out.println("Factorial de los números del 0 al 10:");
    for (int i = 0; i <= 10; i++) {
        System.out.println(i + "! = " + factorialCola(i, 1));
    }
}