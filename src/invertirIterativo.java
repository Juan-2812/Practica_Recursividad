public static String invertirIterativo(String s) {
    char[] arr = s.toCharArray();
    for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    return new String(arr);
}

void main(String[] args) {
    System.out.println("=== Invertir Cadenas (Iterativo) ===");

    String[] pruebas = {
            "Hola",
            "Java",
            "Programación",
            "12345",
            "a",
            "",
            "Locura",
            "reconocer"
    };

    for (String s : pruebas) {
        String invertida = invertirIterativo(s);
        System.out.println("Original: \"" + s + "\"");
        System.out.println("Invertida: \"" + invertida + "\"");

        if (s.length() > 0 && s.equals(invertida)) {
            System.out.println("  → ¡Es un palíndromo!");
        }
        System.out.println();
    }
}