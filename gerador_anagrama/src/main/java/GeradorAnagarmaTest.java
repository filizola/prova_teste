import java.util.*;

public class GeradorAnagarmaTest {

    private static int testesRealizados = 0;
    private static int testesAprovados = 0;


    public static void main(String[] args) {
        System.out.println("=== INICIANDO TESTES UNITÁRIOS ===\n");
        testarCasoSimples();
        testarCasoLetraUnica();
        testarCasoQuatroLetras();
        testarEntradaVazia();
        testarEntradaNula();
        testarEntradaComNumeros();
        testarLetrasRepetidas();
        testarEntradaComEspacos();
        exibirRelatorioFinal();
    }


    /**
     * Teste básico com três letras distintas.
     */
    private static void testarCasoSimples() {
        System.out.println("Teste 1: Caso simples (abc)");
        try {
            List<String> resultado = GeradorAnagrama.gerarAnagramas("abc");
            List<String> esperado = Arrays.asList("abc", "acb", "bac", "bca", "cab", "cba");


            Collections.sort(resultado);
            Collections.sort(esperado);


            verificarResultado(resultado.equals(esperado),
                    "Anagramas de 'abc'",
                    esperado.toString(),
                    resultado.toString());


        } catch (Exception e) {
            falharTeste("Teste 1", "Não deveria lançar exceção", e.getMessage());
        }
    }


    /**
     * Teste com apenas uma letra.
     */
    private static void testarCasoLetraUnica() {
        System.out.println("Teste 2: Caso letra única (a)");
        try {
            List<String> resultado = GeradorAnagrama.gerarAnagramas("a");
            List<String> esperado = List.of("a");


            verificarResultado(resultado.equals(esperado),
                    "Anagrama de 'a'",
                    esperado.toString(),
                    resultado.toString());


        } catch (Exception e) {
            falharTeste("Teste 2", "Não deveria lançar exceção", e.getMessage());
        }
    }


    /**
     * Teste com quatro letras distintas.
     */
    private static void testarCasoQuatroLetras() {
        System.out.println("Teste 3: Caso quatro letras (abcd)");
        try {
            List<String> resultado = GeradorAnagrama.gerarAnagramas("abcd");


            int quantidadeEsperada = 24;
            boolean quantidadeCorreta = resultado.size() == quantidadeEsperada;


            // Verifica se não há duplicatas
            Set<String> anagramasUnicos = new HashSet<>(resultado);
            boolean semDuplicatas = anagramasUnicos.size() == resultado.size();


            verificarResultado(quantidadeCorreta && semDuplicatas,
                    "Anagramas de 'abcd' (quantidade e unicidade)",
                    quantidadeEsperada + " anagramas únicos",
                    resultado.size() + " anagramas, " + anagramasUnicos.size() + " únicos");


        } catch (Exception e) {
            falharTeste("Teste 3", "Não deveria lançar exceção", e.getMessage());
        }
    }


    /**
     * Teste com entrada vazia (deve lançar exceção).
     */
    private static void testarEntradaVazia() {
        System.out.println("Teste 4: Entrada vazia");
        try {
            GeradorAnagrama.gerarAnagramas("");
            falharTeste("Teste 4", "Deveria lançar IllegalArgumentException", "Nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificarResultado(true,
                    "Entrada vazia deve lançar exceção",
                    "IllegalArgumentException",
                    "IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            falharTeste("Teste 4", "IllegalArgumentException", e.getClass().getSimpleName());
        }
    }


    /**
     * Teste com entrada nula (deve lançar exceção).
     */
    private static void testarEntradaNula() {
        System.out.println("Teste 5: Entrada nula");
        try {
            GeradorAnagrama.gerarAnagramas(null);
            falharTeste("Teste 5", "Deveria lançar IllegalArgumentException", "Nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificarResultado(true,
                    "Entrada nula deve lançar exceção",
                    "IllegalArgumentException",
                    "IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            falharTeste("Teste 5", "IllegalArgumentException", e.getClass().getSimpleName());
        }
    }


    /**
     * Teste com entrada contendo números (deve lançar exceção).
     */
    private static void testarEntradaComNumeros() {
        System.out.println("Teste 6: Entrada com números");
        try {
            GeradorAnagrama.gerarAnagramas("a1b");
            falharTeste("Teste 6", "Deveria lançar IllegalArgumentException", "Nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificarResultado(true,
                    "Entrada com números deve lançar exceção",
                    "IllegalArgumentException",
                    "IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            falharTeste("Teste 6", "IllegalArgumentException", e.getClass().getSimpleName());
        }
    }


    /**
     * Teste com letras repetidas (deve lançar exceção).
     */
    private static void testarLetrasRepetidas() {
        System.out.println("Teste 7: Letras repetidas");
        try {
            GeradorAnagrama.gerarAnagramas("aab");
            falharTeste("Teste 7", "Deveria lançar IllegalArgumentException", "Nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificarResultado(true,
                    "Letras repetidas devem lançar exceção",
                    "IllegalArgumentException",
                    "IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            falharTeste("Teste 7", "IllegalArgumentException", e.getClass().getSimpleName());
        }
    }


    /**
     * Teste com entrada contendo espaços (deve lançar exceção).
     */
    private static void testarEntradaComEspacos() {
        System.out.println("Teste 8: Entrada com espaços");
        try {
            GeradorAnagrama.gerarAnagramas("a b");
            falharTeste("Teste 8", "Deveria lançar IllegalArgumentException", "Nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificarResultado(true,
                    "Entrada com espaços deve lançar exceção",
                    "IllegalArgumentException",
                    "IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            falharTeste("Teste 8", "IllegalArgumentException", e.getClass().getSimpleName());
        }
    }


    /**
     * Verifica o resultado de um teste e exibe o relatório.
     */
    private static void verificarResultado(boolean passou, String descricao, String esperado, String obtido) {
        testesRealizados++;
        if (passou) {
            testesAprovados++;
            System.out.println("PASSOU - " + descricao);
        } else {
            System.out.println("FALHOU - " + descricao);
            System.out.println("Esperado: " + esperado);
            System.out.println("Obtido: " + obtido);
        }
        System.out.println();
    }


    /**
     * Registra um teste que falhou por exceção inesperada.
     */
    private static void falharTeste(String teste, String esperado, String obtido) {
        testesRealizados++;
        System.out.println("FALHOU - " + teste);
        System.out.println("Esperado: " + esperado);
        System.out.println("Obtido: " + obtido);
        System.out.println();
    }


    /**
     * Exibe o relatório final dos testes.
     */
    private static void exibirRelatorioFinal() {
        System.out.println("=== RELATÓRIO FINAL DOS TESTES ===");
        System.out.println("Testes realizados: " + testesRealizados);
        System.out.println("Testes aprovados: " + testesAprovados);
        System.out.println("Testes falharam: " + (testesRealizados - testesAprovados));
        System.out.println("Taxa de sucesso: " + String.format("%.1f", (testesAprovados * 100.0 / testesRealizados)) + "%");
    }
}
