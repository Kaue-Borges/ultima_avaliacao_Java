package atividadeavaliativa;
public abstract class Robo{

    private int codigo;
    private String nome;
    private int ataque;
    private int defesa;
    private int energia_atual = 100;
    private int vitorias = 0;
    private int derrotas = 0;
    private int pontos = 0;
    private int empates = 0;
    private int combatesRealizados = 0;
    private String tipo;

    public Robo(int codigo, String nome, int ataque, int defesa, String tipo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("o código precisa ser maior que zero.");
        }
        if (nome == null || nome.trim().isEmpty() || nome.trim().length() > 100) {
            throw new IllegalArgumentException("o nome não pode ficar vazio nem passar de 100 caracteres.");
        }
        if (!atributosValidos(ataque, defesa)) {
            throw new IllegalArgumentException("o ataque precisa ficar entre 10 e 30 e a defesa entre 0 e 20.");
        }
        this.codigo = codigo;
        this.nome = nome.trim();
        this.ataque = ataque;
        this.defesa = defesa;
        this.tipo = tipo;
    }

    
    protected Robo(int codigo, String nome, int ataque, int defesa, String tipo,
                   int energia, int vitorias, int derrotas, int empates, int pontos) {
        this(codigo, nome, ataque, defesa, tipo);
        if (energia < 0 || energia > 100 || vitorias < 0 || derrotas < 0
                || empates < 0 || pontos < 0
                || (long) vitorias + derrotas + empates > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("os dados salvos desse robo estão fora das regras.");
        }
        this.energia_atual = energia;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.pontos = pontos;
        this.combatesRealizados = vitorias + derrotas + empates;
    }

    public int getEmpates() {
        return this.empates;
    }

    public void recuperar(int quantidade) {
        if (quantidade <= 0 || quantidade % 10 != 0) {
            throw new IllegalArgumentException("me passa uma quantidade positiva e de 10 em 10, tipo 10, 20 ou 30.");
        }
        if (quantidade > 100 - this.energia_atual) {
            throw new IllegalArgumentException("essa recuperação faria a energia passar de 100.");
        }
        int custo = quantidade / 10;
        if (this.pontos < custo) {
            throw new IllegalArgumentException("esse robo não tem pontos suficientes pra recuperar essa energia.");
        }
        this.energia_atual += quantidade;
        this.pontos -= custo;
    }

    public boolean podeExcluir() {
        return this.combatesRealizados == 0;
    }

    public void receberFolga() {
        if (this.pontos == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("esse robo chegou no limite de pontos que o programa consegue guardar.");
        }
        this.pontos++;
    }

    public double aproveitamento() {
        if (this.combatesRealizados == 0) {
            return 0;
        }
        return 100.0 * this.vitorias / this.combatesRealizados;
    }

    public void validarRegistroCombate() {
        if (this.combatesRealizados == Integer.MAX_VALUE
                || this.pontos > Integer.MAX_VALUE - 3) {
            throw new IllegalArgumentException("esse robo chegou no limite de pontos ou combates que o programa consegue guardar.");
        }
    }

    public static boolean atributosValidos(int ataque, int defesa) {
        if (ataque < 10 || ataque > 30 || defesa < 0 || defesa > 20) {
            return false;
        }
        return true;
    }

    public int getCodigo() {
        return this.codigo;
    }
    public String getNome() {
        return this.nome;
    }
    public int getAtaque() {
        return this.ataque;
    }
    public int getDefesa() {
        return this.defesa;
    }
    public int getEnergiaAtual() {
        return this.energia_atual;
    }
    public int getVitorias() {
        return this.vitorias;
    }
    public int getDerrotas() {
        return this.derrotas;
    }
    public int getPontos() {
        return this.pontos;
    }
    public int getCombatesRealizados() {
        return this.combatesRealizados;
    }
    public String getTipo() {
        return this.tipo;
    }

    public int ataqueDoGolpe() {
        return this.ataque;
    }
    public int reduzirDanoRecebido(int dano) {
        return dano;
    }

    public boolean podeLutar() {
        return this.energia_atual >= 30;
    }

    public void receberDano(int dano) {
        if (dano > 0) {
            this.energia_atual = this.energia_atual - dano;
            if (this.energia_atual < 0) {
                this.energia_atual = 0;
            }
        }
    }
    public int calcularDano(Robo adversario, int rodada){
        int dano = this.ataqueDoGolpe() - adversario.getDefesa();
        if (dano < 5) {
            dano = 5;
        }

        if (rodada % 2 == 0) {
            dano += 5;
        }
        dano = adversario.reduzirDanoRecebido(dano);
        return dano;
    }
    public void registrarVitoria() {
        validarRegistroCombate();
        this.vitorias++;
        this.pontos += 3;
        this.combatesRealizados++;
    }
    public void registrarDerrota() {
        validarRegistroCombate();
        this.derrotas++;
        this.combatesRealizados++;
    }
    public void registrarEmpate() {
        validarRegistroCombate();
        this.empates++;
        this.pontos ++;
        this.combatesRealizados++;
    }
    public void exibirStatus() {
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Nome: " + this.nome);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Ataque: " + this.ataque);
        System.out.println("Defesa: " + this.defesa);
        System.out.println("Energia atual: " + this.energia_atual);
        System.out.println("Vitórias: " + this.vitorias);
        System.out.println("Derrotas: " + this.derrotas);
        System.out.println("Empates: " + this.empates);
        System.out.println("Pontos: " + this.pontos);
        System.out.println("Combates realizados: " + this.combatesRealizados);

        if (this.energia_atual >= 30) {
            System.out.println("Situação: disponível");
        } else { 
            System.out.println("Situação: em recuperação");
        }

    }
    
}
