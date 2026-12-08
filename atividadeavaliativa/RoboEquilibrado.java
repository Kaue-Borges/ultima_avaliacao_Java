package atividadeavaliativa;
public class RoboEquilibrado extends Robo {

    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa, "Equilibrado");
    }
    RoboEquilibrado(int codigo, String nome, int ataque, int defesa,
            int energia, int vitorias, int derrotas, int empates, int pontos) {
        super(codigo, nome, ataque, defesa, "Equilibrado",
                energia, vitorias, derrotas, empates, pontos);
    }

}
