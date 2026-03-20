public static int potenciaRapida(int x, int n) {
    if (n == 0) return 1;
    if (n % 2 == 0) {
        int mitad = potenciaRapida(x, n / 2);
        return mitad * mitad;
    } else {
        return x * potenciaRapida(x, n - 1);
    }
}

void main(String[] args) {
    System.out.println("Potencia Rápida");

    System.out.println("Potencias de 2:");
    for (int i = 0; i <= 10; i++) {
        System.out.println("2^" + i + " = " + potenciaRapida(2, i));
    }

}