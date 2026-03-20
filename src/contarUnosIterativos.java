public static int contarUnosIterativo(int[] a) {
    int contador = 0;
    for (int i = 0; i < a.length; i++) {
        if (a[i] == 1) contador++;
    }
    return contador;
}

void main(String[] args) {
    System.out.println("Contar Unos en Array");

    int[] array1 = {1, 0, 2, 1, 3, 1, 4, 5, 1};
    System.out.print("Array 1: [");
    for (int i = 0; i < array1.length; i++) {
        System.out.print(array1[i] + (i < array1.length - 1 ? ", " : ""));
    }
    System.out.println("] → " + contarUnosIterativo(array1) + " unos");

}