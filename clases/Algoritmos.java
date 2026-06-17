package clases;

public class Algoritmos {
    // esPar() : el cual recibe como parámetro un número entero. Este método se
    // encarga de retornar true si el número es par, false si el número es impar.
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // esPrimo() : el cual recibe como parámetro un número entero. Este método se
    // encarga de retornar true si el número es primo, false de lo contrario. Un
    // número primo es aquel que tiene únicamente dos divisores, el número 1 y el
    // mismo número.
    public static boolean esPrimo(int numero) {
        if (numero <= 1)
            return false;
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0)
                return false;
        }
        return true;
    }

    // stringEnReversa : el cual recibe como parámetro un String. Este método se
    // encarga de retornar el String recibido escrito de atrás hacia adelante.
    // Recuerda que un String puede accederse con un índice, cada caracter
    // representa una posición del String.
    public static String stringEnReversa(String texto) {
        String reversa = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            reversa += texto.charAt(i);
        }
        return reversa;
    }

    // esPalindromo : el cual recibe como parámetro un String. Este método se
    // encarga de retornar true si el String es un palíndromo, false de lo
    // contrario. Un palíndromo es aquel texto que se escribe igual de izquierda a
    // derecha y de derecha a izquierda.
    public static boolean esPalindromo(String texto) {
        String reversa = stringEnReversa(texto);
        return texto.equals(reversa);
    }

    // secuenciaFizzBuzz : el cual recibe como parámetro un número entero. Este
    // método se encarga de imprimir en terminal la secuencia FizzBuzz la cual se
    // genera de la siguiente forma:
    // Imprime en terminal del número 1 hasta el número dado como parámetro.
    // Reemplazar cada número divisible por 3 por la palabra Fizz.
    // Reemplazar cada número divisible por 5 por la palabra Buzz.
    // Reemplazar cada número divisible por ambos 3 y 5 por FizzBuzz Ejemplo:
    // secuenciaFizzBuzz(15)
    // 1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz
    public static void secuenciaFizzBuzz(int numero) {
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

}

// metodos estaticos: esPar(), esPrimo(), stringEnReversa, esPalindromo,
// secuenciaFizzBuzz.
