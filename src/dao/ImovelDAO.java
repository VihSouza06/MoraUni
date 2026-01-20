package dao;

import conexao.ConexaoBanco;
import entidades.Imovel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImovelDAO {
    public void inserirImovel(Imovel imovel) {
        String sql = "INSERT INTO imoveis (id_proprietario, titulo, descricao, " +
                "endereco, cidade, estado, preco_mensal, vagas_quarto, disponivel) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, imovel.getIdProprietario());
            stmt.setString(2, imovel.getTitulo());
            stmt.setString(3, imovel.getDescricao());
            stmt.setString(4, imovel.getEndereco());
            stmt.setString(5, imovel.getCidade());
            stmt.setString(6, imovel.getEstado());
            stmt.setDouble(7, imovel.getPrecoMensal());
            stmt.setInt(8, imovel.getVagasQuarto());
            stmt.setBoolean(9, imovel.isDisponivel());

            int resultado = stmt.executeUpdate();
            if (resultado == 1){
                System.out.println("\nImovel inserido com sucesso!");
            } else {
                System.out.println("\nErro ao inserir imóvel");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao inserir imóvel: " + e.getMessage());
        }
    }

    public List<Imovel> listarImoveis() {
        List<Imovel> lista = new ArrayList<>();
        String sql = "SELECT * FROM imoveis";

        try (Connection conexao = ConexaoBanco.getConexao();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Imovel i = new Imovel(
                        rs.getInt("id"),
                        rs.getInt("id_proprietario"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getString("endereco"),
                        rs.getString("cidade"),
                        rs.getString("estado"),
                        rs.getDouble("preco_mensal"),
                        rs.getInt("vagas_quarto"),
                        rs.getBoolean("disponivel")
                );
                lista.add(i);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar imóveis: " + e.getMessage());
        }

        return lista;
    }

    public void atualizarImovel(Imovel imovel) {
        String sql = "UPDATE imoveis SET endereco = ?, preco_mensal = ?, " +
                "descricao = ?, disponivel = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, imovel.getEndereco());
            stmt.setDouble(2, imovel.getPrecoMensal());
            stmt.setString(3, imovel.getDescricao());
            stmt.setBoolean(4, imovel.isDisponivel());
            stmt.setInt(5, imovel.getId());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nImóvel atualizado com sucesso!");
            } else {
                System.out.println("\nNenhum imóvel encontrado com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao atualizar imóvel: " + e.getMessage());
        }
    }

    public void excluirImovel(int id) {
        String sql = "DELETE FROM imoveis WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("\nImóvel excluído com sucesso!");
            } else {
                System.out.println("\nNenhum imóvel encontrado com o ID informado.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao excluir imóvel: " + e.getMessage());
        }
    }
}

