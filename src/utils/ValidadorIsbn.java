package utils;

public class ValidadorIsbn {

    public static String normaliza(String isbn){
        return isbn.toUpperCase().trim().replaceAll("[\\s-]", "");
    }

    /** Recebe uma String e valida se ela está em conformidade com o formato do tipo ISBN-10
     * Devolve um bool: true, se passar em todos os critérios, false se falhar em algum.
     * Critérios:
     * 1. Deve possuir exatamente 10 caracteres
     * 2. Os nove primeiros caracteres devem ser numéricos (0-9)
     * 3. O décimo caractere é o dígito verificador, que pode ser numérico (0-9) ou 'X', que representa o valor inteiro 10
     * 4. Para validar o dígito verificador:
     *  4.1 Multiplique cada dígito pelo seu peso decrescente (1º digito x 10, 2º dígito x 9 [...] 10º dígito por 1 (converter x para 10))
     *  4.2 O módulo de 11 da soma dos pesos ponderados deve ser igual a zero (soma % 11 == 0)
     */
    public static boolean validaIsbn10(String isbn) {

        if (novePrimeirosSaoDigitos(isbn) && decimoEhDigitoOuX(isbn)) {
            return moduloSomaPonderadaEhZero(isbn);
        }
        return false;
    }
//    Auxiliares de validaIsbn10
    private static boolean novePrimeirosSaoDigitos(String isbn) {
        String novePrimeiros = isbn.substring(0, 9);
        for (int i = 0; novePrimeiros.length() > i; i++) {
            if (!Character.isDigit(novePrimeiros.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean decimoEhDigitoOuX(String isbn) {
        char decimoDigito = isbn.charAt(9);
        return Character.isDigit(decimoDigito) || (decimoDigito == 'X');
    }

    private static boolean moduloSomaPonderadaEhZero(String isbn) {
        int soma = 0;
        int peso = 10;
        char decimoDigito = isbn.charAt(9);

        for (int i = 0; i < 9; i++) {
            int charParseado = Character.getNumericValue(isbn.charAt(i));
            int digitoInt = charParseado * peso;
            soma += digitoInt;
            peso--;
        }

        if (decimoDigito == 'X') {
            soma += 10;
        } else {
            soma += Character.getNumericValue(isbn.charAt(9));
        }

        return soma % 11 == 0;
    }

    /** Recebe uma String e valida se ela está em conformidade com o formato do tipo ISBN-13
     * Devolve um bool: true, se passar em todos os critérios, false se falhar em algum.
     * Critérios:
     * 1. Deve possuir exatamente 13 caracteres
     * 2. (Prefixo) Começa obrigatoriamente com 978 ou 979
     * 3. (Corpo) Composto por 9 dígitos (0-9)
     * 4. (Dígito verificador) 13º caractere
     *      4.1 Dígitos em posições ímpares (1º, 3ª, 5ª...) têm peso 1
     *      4.2 Dígitos em posições pares (2ª, 4ª, 6ª...) têm peso 3
     *      4.3 o módulo de 10 da soma ponderada deve ser igual a 0 (soma % 10 == 0)
     */
    public static boolean validaIsbn13(String isbn) {
        if (validaPrefixo(isbn) && validaDigitos(isbn)) {
            return validaDigitoVerificador(isbn);
        }
        return false;
    }

//    Auxiliares de validaIsbn13
    private static boolean validaPrefixo(String isbn) {
        return isbn.startsWith("978") || isbn.startsWith("979");
    }

    private static boolean validaDigitos(String isbn) {
        String corpo = isbn.substring(3);
        for (int i = 0; corpo.length() > i; i++) {
            if (!Character.isDigit(corpo.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean validaDigitoVerificador(String isbn) {
        int soma = 0;
        for (int i = 0; isbn.length() > i; i++) {
            int charParseado = Character.getNumericValue(isbn.charAt(i));
            if (i % 2 == 0) {
                soma += charParseado;
            }
            if (i % 2 == 1) {
                soma += charParseado * 3;
            }
        }
        return soma % 10 == 0;
    }
}

