package dao;

import conexao.ConexaoBanco;
import entidades.Locacao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LocacaoDAO {

    public void inserirLocacao(Locacao locacao) {
        String sql = "INSERT INTO locacoes (id_apartamento, id_estudante, " +
                "data_inicio, data_fim, status) VALUES (?, ?, ?, ?, 'ativa')";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, locacao.getIdImovel());
            stmt.setInt(2, locacao.getIdUsuario());
            stmt.setDate(3, locacao.getDataInicio());
            stmt.setDate(4, locacao.getDataFim());

            int resultado = stmt.executeUpdate();
            if (resultado == 1){
                System.out.println("\nLocacao inserida com sucesso!");
            } else {
                System.out.println("\nErro ao inserir locação.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao inserir locação: " + e.getMessage());
        }
    }

    public List<Locacao> listarLocacoes() {
        List<Locacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM locacoes";

        try (Connection conexao = ConexaoBanco.getConexao();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Locacao l = new Locacao(
                        rs.getInt("id"),
                        rs.getInt("id_apartamento"),
                        rs.getInt("id_estudante"),
                        rs.getDate("data_inicio"),
                        rs.getDate("data_fim"),
                        rs.getString("status")
                );
                lista.add(l);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar locações: " + e.getMessage());
        }

        return lista;

    }

    public void atualizarLocacao(Locacao locacao) {
        String sql = "UPDATE locacoes SET data_inicio = ?, data_fim = ?, status = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDate(1, locacao.getDataInicio());
            stmt.setDate(2, locacao.getDataFim());
            stmt.setString(3, "finalizada");
            stmt.setInt(4, locacao.getId());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nLocação atualizada com sucesso!");
            } else {
                System.out.println("\nNenhuma locação encontrada com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao atualizar locação: " + e.getMessage());
        }
    }

    public void excluirLocacao(int id) {
        String sql = "DELETE FROM locacoes WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nLocação excluída com sucesso!");
            } else {
                System.out.println("\nNenhuma locação encontrada com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao excluir locação: " + e.getMessage());
        }
    }
}

