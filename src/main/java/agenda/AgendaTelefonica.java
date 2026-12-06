package agenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Gerencia os contatos persistidos no banco de dados (CRUD via JDBC). */
public class AgendaTelefonica {

    /** CREATE: adiciona um novo contato. */
    public void adicionarContato(Contato contato) throws SQLException {
        if (contato.getNome() == null || contato.getNome().isBlank())
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        String sql = "INSERT INTO contato (nome, telefone, email) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, contato.getNome().trim());
            ps.setString(2, contato.getTelefone());
            ps.setString(3, contato.getEmail());
            ps.executeUpdate();
        }
    }

    /** DELETE: remove um contato pelo nome. */
    public void removerContato(String nome) throws SQLException, ContatoNaoEncontradoException {
        String sql = "DELETE FROM contato WHERE nome = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            if (ps.executeUpdate() == 0) throw new ContatoNaoEncontradoException(nome);
        }
    }

    /** READ: busca um contato pelo nome. */
    public Contato buscarContato(String nome) throws SQLException, ContatoNaoEncontradoException {
        String sql = "SELECT nome, telefone, email FROM contato WHERE nome = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return new Contato(rs.getString("nome"), rs.getString("telefone"), rs.getString("email"));
            }
        }
        throw new ContatoNaoEncontradoException(nome);
    }

    /** READ: lista todos os contatos em ordem alfabética. */
    public List<Contato> listarContatos() throws SQLException {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT nome, telefone, email FROM contato ORDER BY nome";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                lista.add(new Contato(rs.getString("nome"), rs.getString("telefone"), rs.getString("email")));
        }
        return lista;
    }

    /** UPDATE: atualiza telefone e e-mail de um contato existente. */
    public void atualizarContato(String nome, String novoTelefone, String novoEmail)
            throws SQLException, ContatoNaoEncontradoException {
        String sql = "UPDATE contato SET telefone = ?, email = ? WHERE nome = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, novoTelefone);
            ps.setString(2, novoEmail);
            ps.setString(3, nome);
            if (ps.executeUpdate() == 0) throw new ContatoNaoEncontradoException(nome);
        }
    }
}
