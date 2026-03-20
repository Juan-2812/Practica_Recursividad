public static int ContarHanoi(int n) {
    if (n == 1) return 1;
    return 2 * ContarHanoi(n - 1) + 1;
}

void main(String[] args) {
    System.out.println("Torres de Hanoi");
    for (int i = 1; i <= 5; i++) {
        System.out.println("Movimientos para " + i + " discos: " + ContarHanoi(i));
    }
}