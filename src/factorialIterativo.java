public static long factorialIterativo(int n) {
    long resultado = 1;
    for (int i = 1; i <= n; i++) {
        resultado = resultado * i;
    }
    return resultado;
}

void main(String[] args) {
    System.out.println("Factorial (Iterativo)");

    System.out.println("Factorial de los números del 0 al 10:");
    for (int i = 0; i <= 10; i++) {
        System.out.println(i + "! = " + factorialIterativo(i));
    }
}