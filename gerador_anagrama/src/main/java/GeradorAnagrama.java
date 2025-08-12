import java.util.*;


public class GeradorAnagrama {


    /**
     * Gera todos os anagramas possíveis a partir de um conjunto de letras distintas.
     *
     * @param letras String contendo as letras distintas para gerar anagramas
     * @return Lista de strings contendo todos os anagramas possíveis
     */
    public static List<String> gerarAnagramas(String letras) {
        // Validação da entrada
        validarEntrada(letras);

        List<String> anagramas = new ArrayList<>();
        char[] caracteres = letras.toCharArray();

        // Ordena os caracteres para garantir ordem consistente
        Arrays.sort(caracteres);

        // Gera permutações usando recursão
        gerarPermutacoesRecursivas(caracteres, 0, anagramas);
        return anagramas;
    }

    /**
     * Valida se a entrada está correta conforme os requisitos.
     *
     * @param letras String a ser validada
     * @throws IllegalArgumentException se a entrada for inválida
     */
    private static void validarEntrada(String letras) {
        if (letras == null) {
            throw new IllegalArgumentException("Entrada não pode ser nula");
        }


        if (letras.isEmpty()) {
            throw new IllegalArgumentException("Entrada não pode estar vazia");
        }


        // Verifica se contém apenas letras
        for (char c : letras.toCharArray()) {
            if (!Character.isLetter(c)) {
                throw new IllegalArgumentException("Entrada deve conter apenas letras");
            }
        }


        // Verifica se todas as letras são distintas
        Set<Character> letrasUnicas = new HashSet<>();
        for (char c : letras.toCharArray()) {
            if (!letrasUnicas.add(c)) {
                throw new IllegalArgumentException("Todas as letras devem ser distintas");
            }
        }
    }


    /**
     * Gera permutações recursivamente usando o algoritmo de Heap.
     *
     * Este método implementa uma abordagem recursiva para gerar todas as permutações
     * possíveis dos caracteres fornecidos.
     *
     * @param caracteres Array de caracteres para permutar
     * @param indiceAtual Índice atual da recursão
     * @param anagramas Lista para armazenar os anagramas gerados
     */
    private static void gerarPermutacoesRecursivas(char[] caracteres, int indiceAtual, List<String> anagramas) {
        // Caso base: se chegamos ao final do array, temos uma permutação completa
        if (indiceAtual == caracteres.length) {
            anagramas.add(new String(caracteres));
            return;
        }


        // Gera permutações trocando elementos
        for (int i = indiceAtual; i < caracteres.length; i++) {
            // Troca caracteres
            trocarCaracteres(caracteres, indiceAtual, i);


            // Recursão para o próximo nível
            gerarPermutacoesRecursivas(caracteres, indiceAtual + 1, anagramas);


            // Desfaz a troca (backtracking)
            trocarCaracteres(caracteres, indiceAtual, i);
        }
    }


    /**
     * Troca dois caracteres de posição no array.
     *
     * @param caracteres Array de caracteres
     * @param indice1 Primeiro índice
     * @param indice2 Segundo índice
     */
    private static void trocarCaracteres(char[] caracteres, int indice1, int indice2) {
        char temp = caracteres[indice1];
        caracteres[indice1] = caracteres[indice2];
        caracteres[indice2] = temp;
    }
}
