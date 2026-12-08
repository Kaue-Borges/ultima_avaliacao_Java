package atividadeavaliativa;
public class RoboOfensivo extends Robo {

    public RoboOfensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa, "Ofensivo");
    }
    RoboOfensivo(int codigo, String nome, int ataque, int defesa,
            int energia, int vitorias, int derrotas, int empates, int pontos) {
        super(codigo, nome, ataque, defesa, "Ofensivo",
                energia, vitorias, derrotas, empates, pontos);
    }

    @Override
    public int ataqueDoGolpe() {
        int ataqueComBonus = getAtaque() + 5;
        return ataqueComBonus;
    }
}
