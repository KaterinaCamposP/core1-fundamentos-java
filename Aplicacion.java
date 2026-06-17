import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        // Prueba de esPar
        System.out.println("Es 4 par? " + Algoritmos.esPar(4)); // true
        System.out.println("Es 7 par? " + Algoritmos.esPar(7)); // false

        // Prueba de esPrimo
        System.out.println("Es 5 primo? " + Algoritmos.esPrimo(5)); // true
        System.out.println("Es 10 primo? " + Algoritmos.esPrimo(10)); // false

        // Prueba de stringEnReversa
        System.out.println("Reversa de Hola es: " + Algoritmos.stringEnReversa("Hola")); // aloH

        // Prueba de esPalindromo
        System.out.println("Es oso un palíndromo? " + Algoritmos.esPalindromo("oso")); // true
        System.out.println("Es 'casa' un palíndromo? " + Algoritmos.esPalindromo("casa")); // false

        // Prueba de secuenciaFizzBuzz
        System.out.println("Secuencia FizzBuzz hasta 15:");
        Algoritmos.secuenciaFizzBuzz(15); // 1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz

    }
}
