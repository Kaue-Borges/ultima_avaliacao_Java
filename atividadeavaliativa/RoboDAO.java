package atividadeavaliativa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RoboDAO {
    private Robo lerRobo(ResultSet resultado) throws SQLException {
        int codigo = resultado.getInt("codigo");
        String nome = resultado.getString("nome");
        int ataque = resultado.getInt("ataque");
        int defesa = resultado.getInt("defesa");
        int energia = resultado.getInt("energia");
        int vitorias = resultado.getInt("vitorias");
        int derrotas = resultado.getInt("derrotas");
        int empates = resultado.getInt("empates");
        int pontos = resultado.getInt("pontos");
        String tipo = resultado.getString("tipo");

        if ("Ofensivo".equals(tipo)) {
            return new RoboOfensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        }
        if ("Defensivo".equals(tipo)) {
            return new RoboDefensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        }
        if ("Equilibrado".equals(tipo)) {
            return new RoboEquilibrado(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        }
        throw new SQLException("esse tipo de robo não existe.");
    }

    public Robo buscar(int codigo) throws SQLException {
        try (Connection conexao = Conexao.abrir()) {
            try (PreparedStatement comando = conexao.prepareStatement("SELECT * FROM robo WHERE codigo = ?")) {
                comando.setInt(1, codigo);
                try (ResultSet resultado = comando.executeQuery()) {
                    if (resultado.next()) {
                        return lerRobo(resultado);
                    }
                    return null;
                }
            }
        }
    }

    public ArrayList<Robo> listar() throws SQLException {
        ArrayList<Robo> robos = new ArrayList<>();
        try (Connection conexao = Conexao.abrir()) {
            try (PreparedStatement comando = conexao.prepareStatement("SELECT * FROM robo ORDER BY ordem_cadastro")) {
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) {
                        robos.add(lerRobo(resultado));
                    }
                    return robos;
                }
            }
        }
    }

    public void incluir(Robo robo) throws SQLException {
        if (buscar(robo.getCodigo()) != null) {
            throw new IllegalArgumentException("já tem um robo com esse código.");
        }
        try (Connection conexao = Conexao.abrir()) {
            String sql = "INSERT INTO robo (codigo, nome, ataque, defesa, tipo) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, robo.getCodigo());
                comando.setString(2, robo.getNome());
                comando.setInt(3, robo.getAtaque());
                comando.setInt(4, robo.getDefesa());
                comando.setString(5, robo.getTipo());
                comando.executeUpdate();
            }
        }
    }

    public void salvarCombate(Robo primeiro, Robo segundo, int energia1, int energia2,
    int pontos1, int pontos2) throws SQLException {
        try (Connection conexao = Conexao.abrir()) {
            conexao.setAutoCommit(false);
            try {
                atualizarCombate(conexao, primeiro, energia1, pontos1);
                if (Boolean.getBoolean("teste.falhaCombate")) {
                    throw new SQLException("falha controlada após a primeira atualização.");
                }
                atualizarCombate(conexao, segundo, energia2, pontos2);
                conexao.commit();
            } catch (SQLException | RuntimeException erro) {
                try {
                    conexao.rollback();
                } catch (SQLException falhaRollback) {
                    erro.addSuppressed(falhaRollback);
                }
                throw erro;
            }
        }
    }

    private void atualizarCombate(Connection conexao, Robo robo, int energiaAnterior,
    int pontosAnteriores) throws SQLException {
        String sql = "UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? "
        + "WHERE codigo = ? AND energia = ? AND pontos = ? "
        + "AND vitorias + derrotas + empates = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, robo.getEnergiaAtual());
            comando.setInt(2, robo.getVitorias());
            comando.setInt(3, robo.getDerrotas());
            comando.setInt(4, robo.getEmpates());
            comando.setInt(5, robo.getPontos());
            comando.setInt(6, robo.getCodigo());
            comando.setInt(7, energiaAnterior);
            comando.setInt(8, pontosAnteriores);
            comando.setInt(9, robo.getCombatesRealizados() - 1);
            if (comando.executeUpdate() != 1) {
                throw new SQLException("não consegui atualizar o robo " + robo.getCodigo());
            }
        }
    }

    public void recuperar(int codigo, int quantidade) throws SQLException {
        Robo robo = buscar(codigo);
        if (robo == null) {
            throw new IllegalArgumentException("não consegui encontrar o robo.");
        }
        int energiaAnterior = robo.getEnergiaAtual();
        int pontosAnteriores = robo.getPontos();
        robo.recuperar(quantidade);
        try (Connection conexao = Conexao.abrir()) {
            String sql = "UPDATE robo SET energia = ?, pontos = ? WHERE codigo = ? AND energia = ? AND pontos = ?";
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, robo.getEnergiaAtual());
                comando.setInt(2, robo.getPontos());
                comando.setInt(3, codigo);
                comando.setInt(4, energiaAnterior);
                comando.setInt(5, pontosAnteriores);
                if (comando.executeUpdate() != 1) {
                    throw new SQLException("não consegui atualizar o robo " + codigo);
                }
            }
        }
    }

    public void folga(int codigo) throws SQLException {
        Robo robo = buscar(codigo);
        if (robo == null) {
            throw new IllegalArgumentException("não consegui encontrar o robo.");
        }
        if (!robo.podeLutar()) {
            throw new IllegalArgumentException("o robo que ia receber a folga não está mais disponível.");
        }
        int pontosAnteriores = robo.getPontos();
        robo.receberFolga();
        try (Connection conexao = Conexao.abrir()) {
            String sql = "UPDATE robo SET pontos = ? WHERE codigo = ? AND pontos = ? AND energia >= 30";
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, robo.getPontos());
                comando.setInt(2, codigo);
                comando.setInt(3, pontosAnteriores);
                if (comando.executeUpdate() != 1) {
                    throw new SQLException("não consegui atualizar o robo " + codigo);
                }
            }
        }
    }

    public void excluir(int codigo) throws SQLException {
        Robo robo = buscar(codigo);
        if (robo == null) {
            throw new IllegalArgumentException("não consegui encontrar o robo.");
        }
        if (!robo.podeExcluir()) {
            throw new IllegalArgumentException("esse robo já lutou, então não dá pra excluir ele.");
        }
        try (Connection conexao = Conexao.abrir()) {
            String sql = "DELETE FROM robo WHERE codigo = ? AND vitorias = 0 AND derrotas = 0 AND empates = 0";
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, codigo);
                if (comando.executeUpdate() != 1) {
                    throw new SQLException("não consegui excluir o robo do banco.");
                }
            }
        }
    }
}
