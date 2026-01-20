package dao;

import conexao.ConexaoBanco;
import entidades.Avaliacao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoDAO {

    public void inserirAvaliacao(Avaliacao avaliacao) {
        String sql = "INSERT INTO avaliacoes (id_usuario, id_imovel, nota, comentario) VALUES (?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, avaliacao.getIdUsuario());
            stmt.setInt(2, avaliacao.getIdImovel());
            stmt.setInt(3, avaliacao.getNota());
            stmt.setString(4, avaliacao.getComentario());

            int resultado = stmt.executeUpdate();
            if (resultado == 1){
                System.out.println("\nAvaliacao inserida com sucesso!");
            } else {
                System.out.println("\nErro ao inserir avaliação.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao inserir avaliação: " + e.getMessage());
        }
    }

    public List<Avaliacao> listarAvaliacoes() {
        List<Avaliacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM avaliacoes";

        try (Connection conexao = ConexaoBanco.getConexao();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Avaliacao a = new Avaliacao(
                        rs.getInt("id"),
                        rs.getInt("id_usuario"),
                        rs.getInt("id_imovel"),
                        rs.getInt("nota"),
                        rs.getString("comentario"),
                        rs.getTimestamp("data_avaliacao")
                );
                lista.add(a);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar avaliações: " + e.getMessage());
        }

        return lista;
    }

    public void atualizarAvaliacao(Avaliacao avaliacao) {
        String sql = "UPDATE avaliacoes SET nota = ?, comentario = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, avaliacao.getNota());
            stmt.setString(2, avaliacao.getComentario());
            stmt.setInt(3, avaliacao.getId());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nAvaliação atualizada com sucesso!");
            } else {
                System.out.println("\nNenhuma avaliação encontrada com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao atualizar avaliação: " + e.getMessage());
        }
    }

    public void excluirAvaliacao(int id) {
        String sql = "DELETE FROM avaliacoes WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nAvaliação excluída com sucesso!");
            } else {
                System.out.println("\nNenhuma avaliação encontrada com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao excluir avaliação: " + e.getMessage());
        }
    }
}

