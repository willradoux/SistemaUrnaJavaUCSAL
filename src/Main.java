// INTEGRANTES DO GRUPO:
// Benedito Bispo, Romilton Carvalho Mota Neto e Willian Nascimento Figueiredo.
package src;

import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static final Scanner scan = new Scanner(System.in);
    private static final String[] nomesChapas = new String[5];
    private static final String[][] nomesCandidatos = new String[5][4];
    private static final int[] votosLegenda = new int[5];
    private static final int[][] votosCandidatos = new int[5][4];
    private static int votosBrancos = 0;
    private static int votosNulos = 0;
    // Cadastro: primeiro as chapas, depois os quatro candidatos de cada uma.
    public static void cadastrarChapas() {
        for (int chapa = 0; chapa < nomesChapas.length; chapa++) {
            nomesChapas[chapa] = lerNomeChapaValido(chapa);
            cadastrarCandidatos(chapa);
        }
    }

    public static String lerNomeChapaValido(int indiceChapa) {
        while (true) {
            System.out.print("Nome da chapa " + (indiceChapa + 1) + ": ");
            String nome = scan.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("O nome não pode ficar vazio.");
                continue;
            }

            boolean repetido = false;
            for (int i = 0; i < indiceChapa; i++) {
                if (nomesChapas[i].equalsIgnoreCase(nome)) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {return nome;}
            System.out.println("Já existe uma chapa com esse nome.");
        }
    }

    public static void cadastrarCandidatos(int indiceChapa) {
        for (int candidato = 0; candidato < nomesCandidatos[indiceChapa].length; candidato++) {
            nomesCandidatos[indiceChapa][candidato] = lerNomeCandidatoValido(indiceChapa, candidato);
        }
    }

    public static String lerNomeCandidatoValido(int indiceChapa, int indiceCandidato) {
        while (true) {
            System.out.print("Nome do candidato " + (indiceCandidato + 1) + " da chapa " + (indiceChapa + 1) + ": ");
            String nome = scan.nextLine().trim();

            if (nome.isEmpty()) {System.out.println("O nome não pode ficar vazio.");continue;}

            boolean repetido = false;
            for (int i = 0; i < indiceCandidato; i++) {
                if (nomesCandidatos[indiceChapa][i].equalsIgnoreCase(nome)) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {return nome;}
            System.out.println("Já existe um candidato com esse nome nessa chapa.");
        }
    }
    // Consultas obrigatórias do enunciado (números começam em 1).
    public static String verNomeChapa(int numeroChapa) {
        if (numeroChapa < 1 || numeroChapa > nomesChapas.length) {
            return "Inválido";
        }
        return nomesChapas[numeroChapa - 1];
    }

    public static String verNomeCandidato(int numeroChapa, int numeroCandidato) {
        if (numeroChapa < 1 || numeroChapa > nomesChapas.length  || numeroCandidato < 1 || numeroCandidato > nomesCandidatos[0].length) {
            return "Inválido";
        }
        return nomesCandidatos[numeroChapa - 1][numeroCandidato - 1];
    }

    public static int verNumeroChapa(String nomeChapa) {
        if (nomeChapa == null) {
            return -1;
        }
        for (int i = 0; i < nomesChapas.length; i++) {
            if (nomesChapas[i] != null && nomesChapas[i].equalsIgnoreCase(nomeChapa.trim())) {
                return i + 1;
            }
        }
        return -1;
    }

    public static int verNumeroCandidato(String nomeCandidato, int numeroChapa) {
        if (nomeCandidato == null || numeroChapa < 1 || numeroChapa > nomesChapas.length) {
            return -1;
        }
        int indiceChapa = numeroChapa - 1;
        for (int i = 0; i < nomesCandidatos[indiceChapa].length; i++) {
            if (nomesCandidatos[indiceChapa][i] != null
                    && nomesCandidatos[indiceChapa][i].equalsIgnoreCase(nomeCandidato.trim())) {
                return i + 1;
            }
        }
        return -1;
    }

    public static int verVotosChapa(int numeroChapa) {
        if (numeroChapa < 1 || numeroChapa > nomesChapas.length) {return -1;}
        int indiceChapa = numeroChapa - 1;
        int total = votosLegenda[indiceChapa];
        for (int votos : votosCandidatos[indiceChapa]) {total += votos;}
        return total;
    }

    public static int verVotosCandidato(int numeroChapa, int numeroCandidato) {
        if (numeroChapa < 1 || numeroChapa > nomesChapas.length || numeroCandidato < 1 || numeroCandidato > nomesCandidatos[0].length) {return -1;}
        return votosCandidatos[numeroChapa - 1][numeroCandidato - 1];
    }
    // Votação: os contadores só mudam após a confirmação.
    public static void abrirOuFecharUrna() {
        while (true) {
            System.out.println("\nSeção pronta: 1 - Iniciar votação | 2 - Encerrar votação");
            String escolha = scan.nextLine().trim();

            if (escolha.equals("1")) {
                System.out.println("Sessão aberta. Aguardando o próximo eleitor.");
                atenderFila();
                return;
            }
            if (escolha.equals("2")) {
                System.out.println("Votação encerrada.");
                return;
            }
            System.out.println("Escolha 1 ou 2.");
        }
    }

    public static void atenderFila() {
        while (true) {
            colherVoto();

            while (true) {
                System.out.println("\n1 - Próximo eleitor | 2 - Encerrar votação");
                String escolha = scan.nextLine().trim();
                if (escolha.equals("1")) {
                    System.out.println("Aguardando o próximo eleitor.");
                    break;
                }
                if (escolha.equals("2")) {
                    System.out.println("Votação encerrada.");
                    return;
                }
                System.out.println("Escolha 1 ou 2.");
            }
        }
    }

    public static void colherVoto() {
        while (true) {
            System.out.println("\n1 - Candidato | 2 - Legenda | 3 - Branco");
            System.out.print("Outra opção será voto nulo. Escolha: ");
            String escolha = scan.nextLine().trim();

            int tipo;
            int chapa = -1;
            int candidato = -1;
            String resumo;

            if (escolha.equals("1")) {
                chapa = lerNumeroDaTela("Número da chapa (1 a 5): ");
                candidato = lerNumeroDaTela("Número do candidato (1 a 4): ");
                if (chapa >= 1 && chapa <= 5 && candidato >= 1 && candidato <= 4) {
                    tipo = 1;
                    resumo = verNomeCandidato(chapa, candidato) + " - " + verNomeChapa(chapa);
                } else {
                    tipo = 4;
                    resumo = "Nulo";
                }
            } else if (escolha.equals("2")) {
                chapa = lerNumeroDaTela("Número da chapa (1 a 5): ");
                if (chapa >= 1 && chapa <= 5) {
                    tipo = 2;
                    resumo = verNomeChapa(chapa);
                } else {
                    tipo = 4;
                    resumo = "Nulo";
                }
            } else if (escolha.equals("3")) {
                tipo = 3;
                resumo = "Em branco";
            } else {
                tipo = 4;
                resumo = "Nulo";
            }

            if (!confirmarNaTela(resumo)) {
                continue;
            }

            if (tipo == 1) {
                votosCandidatos[chapa - 1][candidato - 1]++;
            } else if (tipo == 2) {
                votosLegenda[chapa - 1]++;
            } else if (tipo == 3) {
                votosBrancos++;
            } else {
                votosNulos++;
            }
            System.out.println("Voto registrado.");
            return;
        }
    }

    public static boolean confirmarNaTela(String resumo) {
        System.out.println("Seu voto: " + resumo);
        while (true) {
            System.out.print("1 - Confirmar | 2 - Corrigir: ");
            String escolha = scan.nextLine().trim();
            if (escolha.equals("1")) {return true;}
            if (escolha.equals("2")) {return false;}
            System.out.println("Escolha 1 ou 2.");
        }
    }

    public static int lerNumeroDaTela(String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException erro) {
            return -1;
        }
    }
    // Cálculos compartilhados pelas consultas da apuração.
    public static int contarVotosValidos() {
        int total = 0;
        for (int chapa = 1; chapa <= 5; chapa++) {
            total += verVotosChapa(chapa);
        }
        return total;
    }

    public static double calcularPercentual(int parte, int total) {
        if (total == 0) {return 0;}
        return parte * 100.0 / total;
    }

    public static int maiorVotacaoIndividual(int numeroChapa) {
        int maior = 0;
        for (int candidato = 1; candidato <= 4; candidato++) {
            if (verVotosCandidato(numeroChapa, candidato) > maior) {
                maior = verVotosCandidato(numeroChapa, candidato);
            }
        }
        return maior;
    }

    public static boolean vemAntesNoRanking(int chapaA, int chapaB) {
        if (verVotosChapa(chapaA) != verVotosChapa(chapaB)) {
            return verVotosChapa(chapaA) > verVotosChapa(chapaB);
        }
        if (maiorVotacaoIndividual(chapaA) != maiorVotacaoIndividual(chapaB)) {
            return maiorVotacaoIndividual(chapaA) > maiorVotacaoIndividual(chapaB);
        }
        return chapaA < chapaB;
    }
    // Telas de resultado, disponíveis somente depois do encerramento.
    public static void mostrarChapaVencedora() {
        int vencedora = 1;
        for (int chapa = 2; chapa <= 5; chapa++) {
            if (vemAntesNoRanking(chapa, vencedora)) {
                vencedora = chapa;
            }
        }

        System.out.println("\nChapa vencedora: " + verNomeChapa(vencedora));
        System.out.println("Total de votos: " + verVotosChapa(vencedora));
        for (int candidato = 1; candidato <= 4; candidato++) {
            System.out.println(verNomeCandidato(vencedora, candidato) + ": "
                    + verVotosCandidato(vencedora, candidato) + " voto(s)");
        }
        System.out.println("Votos de legenda: " + votosLegenda[vencedora - 1]);
    }

    public static void mostrarCandidatoMaisVotado() {
        int maior = 0;
        for (int chapa = 1; chapa <= 5; chapa++) {
            if (maiorVotacaoIndividual(chapa) > maior) {
                maior = maiorVotacaoIndividual(chapa);
            }
        }

        System.out.println("\nCandidato(s) mais votado(s):");
        for (int chapa = 1; chapa <= 5; chapa++) {
            for (int candidato = 1; candidato <= 4; candidato++) {
                if (verVotosCandidato(chapa, candidato) == maior) {
                    System.out.printf(Locale.forLanguageTag("pt-BR"),
                            "%s | Chapa: %s | Votos: %d | %.2f%% dos votos válidos%n",
                            verNomeCandidato(chapa, candidato), verNomeChapa(chapa), maior,
                            calcularPercentual(maior, contarVotosValidos()));
                }
            }
        }
    }

    public static void mostrarDesempenhoChapas() {
        int validos = contarVotosValidos();
        System.out.println("\nDesempenho das chapas:");
        for (int chapa = 1; chapa <= 5; chapa++) {
            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "%s | Total: %d | Legenda: %d | %.2f%% dos votos válidos%n",
                    verNomeChapa(chapa), verVotosChapa(chapa), votosLegenda[chapa - 1],
                    calcularPercentual(verVotosChapa(chapa), validos));
        }
    }

    public static void mostrarResultadoGeral() {
        int validos = contarVotosValidos();
        int totalGeral = validos + votosBrancos + votosNulos;
        System.out.println("\nResultado geral:");
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Válidos: %d (%.2f%%)%n", validos, calcularPercentual(validos, totalGeral));
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Brancos: %d (%.2f%%)%n", votosBrancos, calcularPercentual(votosBrancos, totalGeral));
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Nulos: %d (%.2f%%)%n", votosNulos, calcularPercentual(votosNulos, totalGeral));
        System.out.println("Total geral: " + totalGeral);
    }

    public static void mostrarRanking() {
        int[] ordem = {1, 2, 3, 4, 5};
        for (int inicio = 0; inicio < ordem.length - 1; inicio++) {
            for (int proxima = inicio + 1; proxima < ordem.length; proxima++) {
                if (vemAntesNoRanking(ordem[proxima], ordem[inicio])) {
                    int troca = ordem[inicio];
                    ordem[inicio] = ordem[proxima];
                    ordem[proxima] = troca;
                }
            }
        }

        int validos = contarVotosValidos();
        System.out.println("\nRanking das chapas:");
        for (int posicao = 0; posicao < ordem.length; posicao++) {
            int chapa = ordem[posicao];
            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "%dº - %s | Total: %d | %.2f%% dos votos válidos%n",
                    posicao + 1, verNomeChapa(chapa), verVotosChapa(chapa),
                    calcularPercentual(verVotosChapa(chapa), validos));
        }
    }

    public static void consultarApuracao() {
        while (true) {
            System.out.println("\nCONSULTAS DA APURAÇÃO");
            System.out.println("1 - Chapa vencedora");
            System.out.println("2 - Candidato mais votado");
            System.out.println("3 - Desempenho das chapas");
            System.out.println("4 - Resultado geral");
            System.out.println("5 - Ranking das chapas (extra)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            String escolha = scan.nextLine().trim();

            if (escolha.equals("1")) {mostrarChapaVencedora();}
            else if (escolha.equals("2")) {mostrarCandidatoMaisVotado();}
            else if (escolha.equals("3")) {mostrarDesempenhoChapas();}
            else if (escolha.equals("4")) {mostrarResultadoGeral();}
            else if (escolha.equals("5")) {mostrarRanking();}
            else if (escolha.equals("0")) {return;}
            else {System.out.println("Opção inválida.");}
        }
    }


    public static void main(String[] args) {
        cadastrarChapas();
        System.out.println("Cadastro concluído. A seção está pronta.");
        abrirOuFecharUrna();
        consultarApuracao();
    }
}
