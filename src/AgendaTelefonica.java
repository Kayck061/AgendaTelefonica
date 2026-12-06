import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Gerencia os contatos no banco de dados (CRUD completo). */
public class AgendaTelefonica {

    // CREATE
    public void adicionarContato(Contato contato) throws SQLException {
        String sql = "INSERT INTO contatos (nome, telefone, email) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, contato.getNome());
            ps.setString(2, contato.getTelefone());
            ps.setString(3, contato.getEmail());
            ps.executeUpdate();
        }
    }

    // DELETE
    public void removerContato(String nome) throws SQLException, ContatoNaoEncontradoException {
        String sql = "DELETE FROM contatos WHERE LOWER(nome) = LOWER(?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            if (ps.executeUpdate() == 0) {
                throw new ContatoNaoEncontradoException(nome);
            }
        }
    }

    // READ (um contato)
    public Contato buscarContato(String nome) throws SQLException, ContatoNaoEncontradoException {
        String sql = "SELECT id, nome, telefone, email FROM contatos WHERE LOWER(nome) = LOWER(?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Contato(rs.getInt("id"), rs.getString("nome"),
                            rs.getString("telefone"), rs.getString("email"));
                }
            }
        }
        throw new ContatoNaoEncontradoException(nome);
    }

    // READ (todos)
    public List<Contato> listarContatos() throws SQLException {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT id, nome, telefone, email FROM contatos ORDER BY nome";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Contato(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("telefone"), rs.getString("email")));
            }
        }
        return lista;
    }

    // UPDATE
    public void atualizarContato(String nomeAtual, Contato novosDados)
            throws SQLException, ContatoNaoEncontradoException {
        String sql = "UPDATE contatos SET nome = ?, telefone = ?, email = ? WHERE LOWER(nome) = LOWER(?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, novosDados.getNome());
            ps.setString(2, novosDados.getTelefone());
            ps.setString(3, novosDados.getEmail());
            ps.setString(4, nomeAtual);
            if (ps.executeUpdate() == 0) {
                throw new ContatoNaoEncontradoException(nomeAtual);
            }
        }
    }
}
