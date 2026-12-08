package atividadeavaliativa;

import java.util.ArrayList;
import java.util.Scanner;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        RoboDAO banco = new RoboDAO();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        try {
            do {
                System.out.println("\ncadastro de robos");
                System.out.println("1 Cadastrar robo");
                System.out.println("2 Lista dos robos");
                System.out.println("3 realizar combate");
                System.out.println("4 buscar robo");
                System.out.println("5 recuperar energia");
                System.out.println("6 rodada geral");
                System.out.println("7 classificação");
                System.out.println("8 estatísticas");
                System.out.println("9 excluir participante");
                System.out.println("0 Sair");
                opcao = lerNumero(scanner, "digite a opção: ");

                try {
                    switch (opcao) {
                        case 1:
                            int codigo = lerNumero(scanner, "me passa o código do robo: ");
                            System.out.print("qual o nome do robo? ");
                            String nome = lerLinha(scanner);
                            int ataque = lerNumero(scanner, "me passa o ataque do robo: ");
                            int defesa = lerNumero(scanner, "me passa a defesa do robo: ");
                            if (!Robo.atributosValidos(ataque, defesa)) {
                                System.out.println("o ataque precisa ficar entre 10 e 30.");
                                System.out.println("a defesa precisa ficar entre 0 e 20.");
                                break;
                            }
                            int tipo = lerNumero(scanner,
                                    "qual o tipo do robo? 1 ofensivo, 2 defensivo, 3 equilibrado: ");
                            Robo robo;
                            if (tipo == 1) {
                                robo = new RoboOfensivo(codigo, nome, ataque, defesa);
                            } else if (tipo == 2) {
                                robo = new RoboDefensivo(codigo, nome, ataque, defesa);
                            } else if (tipo == 3) {
                                robo = new RoboEquilibrado(codigo, nome, ataque, defesa);
                            } else {
                                System.out.println("esse tipo não existe.");
                                break;
                            }
                            banco.incluir(robo);
                            System.out.println("robo cadastrado e salvo no banco.");
                            break;
                        case 2:
                            ArrayList<Robo> robos = banco.listar();
                            if (robos.isEmpty()) {
                                System.out.println("não tem nenhum robo cadastrado ainda.");
                            }
                            for (Robo r : robos) {
                                r.exibirStatus();
                            }
                            break;
                        case 3:
                            int codigo1 = lerNumero(scanner, "me passa o código do primeiro robo: ");
                            int codigo2 = lerNumero(scanner, "me passa o código do segundo robo: ");
                            System.out.println(realizarCombate(banco, codigo1, codigo2));
                            break;
                        case 4:
                            int codigoBusca = lerNumero(scanner, "me passa o código do robo: ");
                            Robo encontrado = banco.buscar(codigoBusca);
                            if (encontrado == null) {
                                System.out.println("não consegui encontrar o robo.");
                            } else {
                                encontrado.exibirStatus();
                            }
                            break;
                        case 5:
                            int codigoRecuperar = lerNumero(scanner, "me passa o código do robo: ");
                            int quantidade = lerNumero(scanner, "quanto de energia você quer recuperar? ");
                            banco.recuperar(codigoRecuperar, quantidade);
                            System.out.println("energia recuperada, já salvei no banco.");
                            break;
                        case 6:
                            rodadaGeral(banco);
                            break;
                        case 7:
                            classificacao(banco.listar());
                            break;
                        case 8:
                            estatisticas(banco.listar());
                            break;
                        case 9:
                            int codigoExcluir = lerNumero(scanner, "me passa o código do robo: ");
                            banco.excluir(codigoExcluir);
                            System.out.println("robo excluído do campeonato.");
                            break;
                        case 0:
                            System.out.println("saindo do programa.");
                            break;
                        default:
                            System.out.println("essa opção não existe.");
                    }
                } catch (IllegalArgumentException erro) {
                    System.out.println("não deu pra fazer: " + erro.getMessage());
                } catch (SQLException erro) {
                    System.out.println("deu erro no banco: " + erro.getMessage());
                    System.out.println("confere os dados pela listagem antes de tentar de novo.");
                }
            } while (opcao != 0);
        } catch (IllegalStateException erro) {
            System.out.println(erro.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static String lerLinha(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("a entrada foi encerrada, vou fechar o programa.");
        }
        return scanner.nextLine();
    }

    private static int lerNumero(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = lerLinha(scanner);
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException erro) {
                System.out.println("digita um número inteiro válido aqui.");
            }
        }
    }

    public static String realizarCombate(RoboDAO banco, int codigo1, int codigo2)
            throws SQLException {
        if (codigo1 == codigo2) {
            throw new IllegalArgumentException("não tem ele lutar contra ele mesmo né cara.");
        }
        Robo robo1 = banco.buscar(codigo1);
        Robo robo2 = banco.buscar(codigo2);
        if (robo1 == null || robo2 == null) {
            throw new IllegalArgumentException("não consegui encontrar os robos.");
        }
        if (!robo1.podeLutar() || !robo2.podeLutar()) {
            throw new IllegalArgumentException(
                    "o robo precisa ter pelo menos 30 de energia pra fazer o combate.");
        }
        robo1.validarRegistroCombate();
        robo2.validarRegistroCombate();
        int energia1 = robo1.getEnergiaAtual();
        int energia2 = robo2.getEnergiaAtual();
        int pontos1 = robo1.getPontos();
        int pontos2 = robo2.getPontos();
        String relato = "";
        relato += ("a luta vai ser entre " +robo1.getNome() + " e " + robo2.getNome()) + "\n";
        Robo primeiro;
        Robo segundo;

        if(robo1.getPontos() < robo2.getPontos() || (robo1.getPontos() == robo2.getPontos() && robo1.getCodigo() < robo2.getCodigo())){
            primeiro = robo1;
            segundo = robo2;
        }
        else{
            primeiro = robo2;
            segundo = robo1;
        }
        relato += ("o robo " + primeiro.getNome() + " vai começar atacando.") + "\n";
        for(int rodada = 1; rodada <=5; rodada++){
            relato += ("rodada " + rodada) + "\n";
            int dano = primeiro.calcularDano(segundo, rodada);
            segundo.receberDano(dano);
            relato += (primeiro.getNome() + " atacou " + segundo.getNome()) + "\n";
            relato += ("dano: " + dano) + "\n";
            relato += ("A energia do " + segundo.getNome() + " é: " + segundo.getEnergiaAtual()) + "\n";
            if(segundo.getEnergiaAtual() == 0){
                relato += (segundo.getNome() + " finish him") + "\n";
                break;
            }
        dano = segundo.calcularDano(primeiro, rodada);
        primeiro.receberDano(dano);
        relato += (segundo.getNome() + " atacou " + primeiro.getNome()) + "\n";
        relato += ("dano: " + dano) + "\n";
        relato += ("A energia do " + primeiro.getNome() + " é: " + primeiro.getEnergiaAtual()) + "\n";
        if(primeiro.getEnergiaAtual() == 0){
            relato += (primeiro.getNome() + " finish him") + "\n";
            break; 
        } 
        }
        if(primeiro.getEnergiaAtual() > segundo.getEnergiaAtual()){
            relato += ("o vencedor é " + primeiro.getNome()) + "\n";
            relato += (" Finish HIMMM ") + "\n";
            primeiro.registrarVitoria();
            segundo.registrarDerrota();
        }
        else if(segundo.getEnergiaAtual() > primeiro.getEnergiaAtual()){
            relato += ("o vencedor é " + segundo.getNome()) + "\n";
            relato += (" Finish HIMMM ") + "\n";
            segundo.registrarVitoria();
            primeiro.registrarDerrota();
        }
        else{
            relato += ("empate cada robo ganha só 1 ponto") + "\n";
            primeiro.registrarEmpate();
            segundo.registrarEmpate();
        }

        banco.salvarCombate(robo1, robo2, energia1, energia2, pontos1, pontos2);
        return relato;
    }

    private static boolean vemAntes(Robo a, Robo b) {
        if (a.getPontos() != b.getPontos()) {
            return a.getPontos() > b.getPontos();
        }
        if (a.getVitorias() != b.getVitorias()) {
            return a.getVitorias() > b.getVitorias();
        }
        if (a.getEnergiaAtual() != b.getEnergiaAtual()) {
            return a.getEnergiaAtual() > b.getEnergiaAtual();
        }
        return a.getCodigo() < b.getCodigo();
    }

    public static ArrayList<Robo> ordenar(ArrayList<Robo> robos) {
        ArrayList<Robo> ordenados = new ArrayList<>();
        for (Robo r : robos) {
            ordenados.add(r);
        }
        for (int i = 0; i < ordenados.size(); i++) {
            for (int j = i + 1; j < ordenados.size(); j++) {
                if (vemAntes(ordenados.get(j), ordenados.get(i))) {
                    Robo auxiliar = ordenados.get(i);
                    ordenados.set(i, ordenados.get(j));
                    ordenados.set(j, auxiliar);
                }
            }
        }
        return ordenados;
    }

    public static void classificacao(ArrayList<Robo> robos) {
        if (robos.isEmpty()) {
            System.out.println("não tem nenhum robo cadastrado ainda.");
            return;
        }
        ArrayList<Robo> ordenados = ordenar(robos);
        for (int i = 0; i < ordenados.size(); i++) {
            Robo r = ordenados.get(i);
            System.out.println((i + 1) + "º | " + r.getCodigo() + " | " + r.getNome()
                    + " | " + r.getTipo() + " | pontos: " + r.getPontos()
                    + " | vitórias: " + r.getVitorias() + " | derrotas: " + r.getDerrotas()
                    + " | empates: " + r.getEmpates() + " | energia: " + r.getEnergiaAtual());
        }
    }

    public static void rodadaGeral(RoboDAO banco) throws SQLException {
        ArrayList<Robo> disponiveis = new ArrayList<>();
        for (Robo r : banco.listar()) {
            if (r.podeLutar()) {
                disponiveis.add(r);
            }
        }
        if (disponiveis.size() < 2) {
            throw new IllegalArgumentException("precisa de pelo menos dois robos disponíveis, então não teve rodada nem folga.");
        }
        ArrayList<Robo> confrontos = ordenar(disponiveis);
        System.out.println("as lutas dessa rodada vão ser essas:");
        for (int i = 0; i + 1 < confrontos.size(); i += 2) {
            System.out.println(confrontos.get(i).getNome() + " x " + confrontos.get(i + 1).getNome());
        }
        try {
            for (int i = 0; i + 1 < confrontos.size(); i += 2) {
                System.out.println(realizarCombate(banco, confrontos.get(i).getCodigo(),
                        confrontos.get(i + 1).getCodigo()));
            }
            if (confrontos.size() % 2 != 0) {
                Robo ultimo = confrontos.get(confrontos.size() - 1);
                banco.folga(ultimo.getCodigo());
                System.out.println("um ponto de folga salvo para " + ultimo.getNome());
            }
            System.out.println("rodada geral finalizada e salva.");
        } catch (SQLException erro) {
            System.out.println("parei a rodada por causa do erro, as lutas que já foram salvas continuam no banco");
            throw erro;
        }
    }

    public static void estatisticas(ArrayList<Robo> robos) {
        System.out.println("Quantidade de robos: " + robos.size());
        if (robos.isEmpty()) {
            System.out.println("ainda não tem robos pra mostrar as estatísticas");
            return;
        }
        double soma = 0;
        for (Robo r : robos) {
            soma += r.getEnergiaAtual();
        }
        System.out.printf("Média de energia: %.2f%n", soma / robos.size());
        System.out.println("Robos em recuperação:");
        boolean encontrou = false;
        for (Robo r : robos) {
            if (!r.podeLutar()) {
                System.out.println(r.getCodigo() + " - " + r.getNome());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum.");
        }
        double maior = -1;
        for (Robo r : robos) {
            if (r.getCombatesRealizados() > 0 && r.aproveitamento() > maior) {
                maior = r.aproveitamento();
            }
        }
        if (maior < 0) {
            System.out.println("nenhum robo lutou ainda, então não tem aproveitamento pra comparar.");
            return;
        }
        System.out.println("Maior aproveitamento:");
        for (Robo r : robos) {
            if (r.getCombatesRealizados() > 0 && r.aproveitamento() == maior) {
                System.out.printf("%s: %.2f%%%n", r.getNome(), r.aproveitamento());
            }
        }
    }
}
