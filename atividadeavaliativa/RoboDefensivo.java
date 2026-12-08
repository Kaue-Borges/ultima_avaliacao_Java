package atividadeavaliativa;
public class RoboDefensivo extends Robo {

    public RoboDefensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa, "Defensivo");
    }

    RoboDefensivo(int codigo, String nome, int ataque, int defesa,
            int energia, int vitorias, int derrotas, int empates, int pontos) {
        super(codigo, nome, ataque, defesa, "Defensivo",
                energia, vitorias, derrotas, empates, pontos);
    }

    @Override
    public int reduzirDanoRecebido(int dano) {
        int danoFinal = dano - 3;
        if (danoFinal < 2) {
            danoFinal = 2;
        }
        return danoFinal;
    }
}
