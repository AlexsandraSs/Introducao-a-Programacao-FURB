package TrabalhoFinal;

import java.util.Random;
import java.util.Scanner;

public class BatalhaNaval {
    public BatalhaNaval() {
        Scanner scanner = new Scanner(System.in);
        // Inicializa os contadores da partida.
        int tentativas = 0;
        int acertos = 0;
        int erros = 0;
        
        int tamanho = 8;
        char[][] tabuleiro = new char[tamanho][tamanho];// Cria a matriz 8x8 que será apresentada ao jogador.
        preencherTabuleiro(tabuleiro);// Preenche o tabuleiro com água e apresenta a matriz inicial.
        imprimirTabuleiro(tabuleiro);

        int[][] identificacaoNavios = new int[tamanho][tamanho];// Guarda o identificador de cada navio em cada posição da matriz.
        int[] partesRestantes = { 0, 4, 3, 3, 2, 2, 2, 1, 1, 1, 1 };// Guarda a quantidade de partes restantes de cada navio. O índice 0 não é utilizado; os índices de 1 a 10 identificam os navios.
        int naviosAfundados = 0;// Inicializa a quantidade de navios afundados.
        char[][] navios = new char[tamanho][tamanho];// Cria a matriz que armazena a posição dos navios.

        preencherNavios(navios);// Preenche a matriz dos navios com posições vazias.
        Random random = new Random();// Cria o objeto responsável por gerar posições e direções aleatórias.

        // Posiciona os 10 navios, informando tamanho, símbolo e identificador.
        posicionarNavio(navios, identificacaoNavios, 4, 'P', 1, random);
        posicionarNavio(navios, identificacaoNavios, 3, 'C', 2, random);
        posicionarNavio(navios, identificacaoNavios, 3, 'C', 3, random);
        posicionarNavio(navios, identificacaoNavios, 2, 'D', 4, random);
        posicionarNavio(navios, identificacaoNavios, 2, 'D', 5, random);
        posicionarNavio(navios, identificacaoNavios, 2, 'D', 6, random);
        posicionarNavio(navios, identificacaoNavios, 1, 'S', 7, random);
        posicionarNavio(navios, identificacaoNavios, 1, 'S', 8, random);
        posicionarNavio(navios, identificacaoNavios, 1, 'S', 9, random);
        posicionarNavio(navios, identificacaoNavios, 1, 'S', 10, random);
        
        jogar(scanner, tabuleiro, navios, identificacaoNavios, partesRestantes,tentativas, acertos, erros, naviosAfundados);// Inicia a partida enviando as matrizes e os contadores para o método jogar.
    }

    // 2. PREPARAÇÃO DA MATRIZ DO JOGADOR: esse metodo tem uma  unica missão colocar água (~) em todas as posições da matriz.
    public void preencherTabuleiro(char[][] tabuleiro) {
        for (int linha = 0; linha < tabuleiro.length; linha++) {
            // Percorre todas as colunas da linha atual.
            for (int coluna = 0; coluna < tabuleiro[linha].length; coluna++) {
                tabuleiro[linha][coluna] = '~';
            }
        }
    }

    // 3. RESPONSAVEL PELA EXIBIÇÃO DO TABULEIRO AO JOGADOR: Exibe o tabuleiro do jogador com os números das linhas e colunas, depois apenas mostra o conteudo que ja esta na matriz.
    private void imprimirTabuleiro(char[][] tabuleiro) {
        System.out.print("   ");
        // Exibe os números das colunas de 1 a 8 o cabalho do meu tabuleiro.
        for (int coluna = 0; coluna < tabuleiro[0].length; coluna++) {
            System.out.print((coluna + 1) + " ");
        }
        System.out.println();
        // Percorre todas as linhas do tabuleiro.
        for (int linha = 0; linha < tabuleiro.length; linha++) {
            // Exibe o número da linha atual indo de 1 a 8.
            System.out.print((linha + 1) + "  ");
            for (int coluna = 0; coluna < tabuleiro[linha].length; coluna++) {
                System.out.print(tabuleiro[linha][coluna] + " "); // mostra o conteudo de cada posição.
            }
            System.out.println();
        }
        System.out.println();
    }
    
    // 4.PREPARAÇÃO DA MATRIZ OCULTA ONDE IRAM FICAR OS NAVIOS: Esse metodo ainda não posiciona os navios, apenas preenche a matriz dos navios com '-' para indicar posições livres.
    private void preencherNavios(char[][] navios) {
        for (int linha = 0; linha < navios.length; linha++) {
            // Percorre todas as colunas da linha atual.
            for (int coluna = 0; coluna < navios[linha].length; coluna++) {
                navios[linha][coluna] = '-'; // Marca a posição como livre.
            }
        }
    }

    // 5. POSICIONAMENTO DOS NAVIOS NA MATRIZ OCULTA: Posiciona um navio aleatoriamente na matriz.
    private void posicionarNavio(char[][] navios, int[][] identificacaoNavio, int tamanhoNavio, char simbolo, int identificador, Random random) {
        boolean navioPosicionado = false; // Controla se o navio já conseguiu ser posicionado.

        // Continua tentando enquanto o navio ainda não tiver sido posicionado.
        while (!navioPosicionado) {
            int linha = random.nextInt(navios.length);
            int coluna = random.nextInt(navios[linha].length);
            int direcao = random.nextInt(2); // Sorteia a direção: 0 para horizontal e 1 para vertical.

            boolean posicaoLivre = true;
            // Verifica se o navio será horizontal e se cabe na linha sorteada.
            if (direcao == 0 && coluna + tamanhoNavio <= navios[linha].length) {
                for (int i = 0; i < tamanhoNavio; i++) {
                    if (navios[linha][coluna + i] != '-') { // Se alguma posição não estiver livre, o navio não poderá ficar ali.
                        posicaoLivre = false;
                    }
                }
                if (posicaoLivre) {// Só posiciona o navio se todas as posições estiverem livres e registra o navio na horizontal.
                    for (int i = 0; i < tamanhoNavio; i++) {
                        navios[linha][coluna + i] = simbolo; // Armazena o símbolo do navio na matriz.
                        identificacaoNavio[linha][coluna + i] = identificador;// Armazena o identificador do navio na mesma posição.
                    }
                    navioPosicionado = true; // Indica que o navio foi posicionado com sucesso.
                }
            }

            // Verifica se o navio será vertical e se cabe na coluna sorteada.
            if (direcao == 1 && linha + tamanhoNavio <= navios.length) {
                for (int i = 0; i < tamanhoNavio; i++) {
                    if (navios[linha + i][coluna] != '-') {
                        posicaoLivre = false;
                    }
                }
                if (posicaoLivre) {
                    for (int i = 0; i < tamanhoNavio; i++) {
                        navios[linha + i][coluna] = simbolo;
                        identificacaoNavio[linha + i][coluna] = identificador;
                    }
                    navioPosicionado = true;
                }
            }
        }
    }

    // 6. CONTROLE DA PARTIDA: Controla os ataques, as tentativas, os acertos, os erros e os navios afundados.
    private void jogar(Scanner scanner, char[][] tabuleiro, char[][] navios,
            int[][] identificacaoNavio, int[] partesRestantes,
            int tentativas, int acertos, int erros, int naviosAfundados) {

        int linha = 0;
        int coluna = 0;

        while (tentativas < 30 && naviosAfundados < 10) { // Continua a partida enquanto houver tentativas e ainda existirem navios.
            boolean posicaoValida = false; // Controla se as coordenadas digitadas são válidas.
            
            while (!posicaoValida) { // Solicita novas coordenadas enquanto a posição não for válida.
                System.out.println("Digite a linha do ataque (1 a 8):");
                linha = scanner.nextInt();
                System.out.println("Digite a coluna do ataque (1 a 8):");
                coluna = scanner.nextInt();

                // Converte as coordenadas de 1 a 8 para índices de 0 a 7.
                linha -= 1;
                coluna -= 1;

                if (linha < 0 || linha >= 8 || coluna < 0 || coluna >= 8) { // Verifica se a linha ou a coluna estão fora dos limites da matriz.
                    System.out.println("Posição inválida!");
                } else {
                    if (tabuleiro[linha][coluna] == 'X' || tabuleiro[linha][coluna] == 'A') {// Verifica se a posição já foi atacada anteriormente.
                        System.out.println("Você já atacou essa posição!");
                    } else {
                        posicaoValida = true;// posição valida e nao atacada.
                        tentativas++; // Conta uma tentativa somente quando o ataque é válido.
                    }
                }
            }

            // Executa o ataque e verifica se o método retornou true (acerto).
            if (realizarAtaque(tabuleiro, navios, linha, coluna)) {
                acertos++; //Aumenta a quantidade de acertos.
                System.out.println("ACERTOU! Um navio foi atingido!");
                int identificador = identificacaoNavio[linha][coluna];// Recupera o identificador do navio atingido naquela posição.
                partesRestantes[identificador]--;// Diminui a quantidade de partes restantes desse navio.

                // Verifica se todas as partes do navio foram atingidas.
                if (partesRestantes[identificador] == 0) {
                    naviosAfundados++;// Aumenta a quantidade de navios afundados.
                    char tipoNavio = navios[linha][coluna];// Recupera o símbolo do navio atingido para identificar seu tipo.

                    if (tipoNavio == 'P') {
                        System.out.println("\nAFUNDOU! Você destruiu um Porta-aviões!");
                    } else if (tipoNavio == 'C') {
                        System.out.println("\nAFUNDOU! Você destruiu um Cruzador!");
                    } else if (tipoNavio == 'D') {
                        System.out.println("\nAFUNDOU! Você destruiu um Destroyer!");
                    } else if (tipoNavio == 'S') {
                        System.out.println("\nAFUNDOU! Você destruiu um Submarino!");
                    }
                }

            } else {
                erros++;// Se o ataque não acertou, aumenta a quantidade de erros.
                System.out.println("ÁGUA! Você errou o ataque.");
            }
            double porcentagem = ((double) acertos / tentativas) * 100; // Calcula a porcentagem de acertos em relação às tentativas realizadas.
            // Exibe o resumo atualizado da partida.
            System.out.printf("Tentativa %d/30 | Acertos: %d | Erros: %d | Taxa: %.2f%% | Navios afundados: %d/10%n", tentativas, acertos, erros, porcentagem, naviosAfundados);
        }

        
        String status = "";// Armazena o resultado final da partida.
        if (naviosAfundados == 10) {
            System.out.println("Parabéns! Você venceu!");
            status = "VITÓRIA!";
        } else {// Se não afundou todos os navios, o jogador perdeu por atingir o limite.
            System.out.println("Fim de jogo! Você perdeu!");
            status = "DERROTA!";
        }
        // Envia os resultados para o método que calcula e exibe as estatísticas.
        exibirEstatisticas(tentativas, acertos, erros, naviosAfundados,status, tabuleiro, navios, partesRestantes);
    }

    // 7. REGISTRO DOS ATAQUES: Verifica se o ataque acertou um navio ou atingiu uma posição com água.
    private boolean realizarAtaque(char[][] tabuleiro, char[][] navios, int linha, int coluna){
        if (navios[linha][coluna] == '-') { // Verifica se a posição escolhida está vazia na matriz dos navios.
            tabuleiro[linha][coluna] = 'X'; // Registra X no tabuleiro para indicar que o ataque errou.
            System.out.println();
            imprimirTabuleiro(tabuleiro);// Atualiza a exibição do tabuleiro.
            return false;// Retorna false para indicar que não houve acerto.
        } else {
            tabuleiro[linha][coluna] = 'A';// Registra A no tabuleiro para indicar que o ataque acertou um navio.
            System.out.println();
            imprimirTabuleiro(tabuleiro);// Atualiza a exibição do tabuleiro.
            return true;// Retorna true para indicar que houve acerto.
        }
    }

    // 8. ESTATÍSTICAS E PONTUAÇÃO FINAL: Calcula e apresenta os resultados, a pontuação e a classificação do jogador.
    private void exibirEstatisticas(int tentativas, int acertos, int erros, int naviosAfundados, String status, char[][] tabuleiro, char[][] navios, int[] partesRestantes) {

        // Exibe o título da área de estatísticas.
        System.out.println("\n========================================");
        System.out.println("         ESTATÍSTICAS FINAIS");
        System.out.println("========================================");
        System.out.println();
        // Exibe o resultado geral da partida.
        System.out.println("Status: " + status);
        System.out.println("Tentativas usadas: " + tentativas + "/30");
        System.out.println("Total de acertos: " + acertos);
        System.out.println("Total de erros: " + erros);
        double porcentagemFinal = ((double) acertos / tentativas) * 100;// Calcula a porcentagem final de acertos.
        System.out.printf("Taxa de acerto: %.2f%%%n", porcentagemFinal);
        System.out.println("Navios afundados: " + naviosAfundados + "/10");
        // Inicializa os contadores de navios afundados por tipo.
        int portaAvioesAfundados = 0;
        int cruzadoresAfundados = 0;
        int destroyersAfundados = 0;
        int submarinosAfundados = 0;
        
        if (partesRestantes[1] == 0) {// Verifica se o porta-aviões foi completamente afundado.
            portaAvioesAfundados = 1;
        }
        if (partesRestantes[2] == 0) {// Verifica se o primeiro cruzador foi afundado.
            cruzadoresAfundados++;
        }
        if (partesRestantes[3] == 0) {// Verifica se o segundo cruzador foi afundado.
            cruzadoresAfundados++;
        }
        if (partesRestantes[4] == 0) {// Verifica se o primeiro destroyer foi afundado.
            destroyersAfundados++;
        }
        if (partesRestantes[5] == 0) {// Verifica se o segundo destroyer foi afundado.
            destroyersAfundados++;
        }
        if (partesRestantes[6] == 0) {// Verifica se o terceiro destroyer foi afundado.
            destroyersAfundados++;
        }
        if (partesRestantes[7] == 0) {// Verifica se o primeiro submarino foi afundado.
            submarinosAfundados++;
        }
        if (partesRestantes[8] == 0) {// Verifica se o segundo submarino foi afundado.
            submarinosAfundados++;
        }
        if (partesRestantes[9] == 0) {// Verifica se o terceiro submarino foi afundado.
            submarinosAfundados++;
        }
        if (partesRestantes[10] == 0) {// Verifica se o quarto submarino foi afundado.
            submarinosAfundados++;
        }

        System.out.println();// Exibe a quantidade de navios afundados de cada tipo.
        System.out.println("- Porta-aviões: " + portaAvioesAfundados + "/1");
        System.out.println("- Cruzadores: " + cruzadoresAfundados + "/2");
        System.out.println("- Destroyers: " + destroyersAfundados + "/3");
        System.out.println("- Submarinos: " + submarinosAfundados + "/4");
        System.out.println();

        int pontuacao = (acertos * 10) + (naviosAfundados * 50) - (erros * 2);// Calcula a pontuação com base nos acertos, navios afundados e erros.
        if (naviosAfundados == 10 && tentativas < 25) {
            pontuacao += 100;// Concede 100 pontos extras se venceu com menos de 25 tentativas.
        }

        // Exibe a pontuação total e o detalhamento dos pontos.
        System.out.println("PONTUAÇÃO FINAL: " + pontuacao + " pontos");
        System.out.println("- Acertos: " + acertos + " x 10 = " + (acertos * 10));
        System.out.println("- Navios afundados: " + naviosAfundados + " x 50 = " + (naviosAfundados * 50));
        System.out.println("- Penalidade erros: " + erros + " x -2 = " + (erros * -2));

        if (naviosAfundados == 10 && tentativas < 25) {// Exibe o bônus somente quando as condições da vitória rápida são atendidas.
            System.out.println("- Bônus vitória rápida: +100");
        }
        System.out.println();

        System.out.print("Classificação: ");
        if (pontuacao > 400) {
            System.out.println("EXCELENTE!");
        } else if (pontuacao >= 300 && pontuacao <= 400) {
            System.out.println("BOM!");
        } else if (pontuacao >= 200 && pontuacao <= 299) {
            System.out.println("REGULAR");
        } else {
            System.out.println("PRECISA MELHORAR.");
        }
        System.out.println("========================================");
        System.out.println();
        imprimirTabuleiroFinal(tabuleiro, navios);// revela a posição dos navios que não foram atingidos.
    }

    // 9. EXIBIÇÃO DO TABULEIRO FINAL: Exibe o tabuleiro final, revelando os navios que não foram atingidos.
    private void imprimirTabuleiroFinal(char[][] tabuleiro, char[][] navios) {
        System.out.print("   ");
        for (int coluna = 0; coluna < tabuleiro[0].length; coluna++) {// Exibe os números das colunas de 1 a 8.
            System.out.print((coluna + 1) + " ");
        }
        System.out.println();

        for (int linha = 0; linha < tabuleiro.length; linha++) {
            System.out.print((linha + 1) + "  ");
            // Percorre todas as colunas da linha atual.
            for (int coluna = 0; coluna < tabuleiro[linha].length; coluna++) {
                if (tabuleiro[linha][coluna] == '~' && navios[linha][coluna] != '-') {
                    System.out.print(navios[linha][coluna] + " ");// Se a posição ainda é água no tabuleiro do jogador, mas contém um navio na matriz dos navios, revela o símbolo.
                } else {
                    System.out.print(tabuleiro[linha][coluna] + " "); // Caso contrário, mantém o símbolo já registrado no tabuleiro.
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // 10. MÉTODO MAIN: cria um objeto e inicia o construtor.
    public static void main(String[] args) {
        new BatalhaNaval();
    }
}
