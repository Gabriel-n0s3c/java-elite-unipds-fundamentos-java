package org.example.database;

import org.example.factory.DatabaseConnectionFactory;
import org.example.model.ItemCardapio;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SQLDatabase implements Database {


    @Override
    public List<ItemCardapio> listaItensCardapio() {

        String sql = "select id, nome, descricao, categoria, preco, preco_promocional from ITEM_CARDAPIO;";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<ItemCardapio> listaItensCardapio = new ArrayList<>();
            while (rs.next()) {
                Long id = rs.getLong("id");
                listaItensCardapio.add(montaObjetoItemCardapio(id, rs));
            }
            return listaItensCardapio;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public int totalItensCardapio() {

        String sql = "select COUNT(*) from ITEM_CARDAPIO;";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int total = 0 ;
            if (rs.next()) {
                total = rs.getInt(1);
               return (int) total;
            }
            return total;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void adicionaItemCardapio(ItemCardapio item) {

        String sql = "INSERT INTO ITEM_CARDAPIO (nome, descricao, categoria, preco, preco_promocional) values (?, ?, ?, ?, ?);";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
            ) {

            ps.setString(1, item.nome());
            ps.setString(2, item.descricao());
            ps.setString(3, item.categoria().name());
            ps.setBigDecimal(4, item.preco());
            ps.setBigDecimal(5, item.precoPromocional());

            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Optional<ItemCardapio> itemCardapioPorId(Long id) {
        String sql = "select id, nome, descricao, categoria, preco, preco_promocional from ITEM_CARDAPIO WHERE id = ?;";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            Optional<ItemCardapio> itemEncontrado = Optional.empty();
            if (rs.next()) {
                ItemCardapio itemCardapio = montaObjetoItemCardapio(id, rs);;
                itemEncontrado = Optional.of(itemCardapio);
            }
            return itemEncontrado;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private ItemCardapio montaObjetoItemCardapio(Long id, ResultSet rs) throws SQLException {
        String nome = rs.getString("nome");
        String descricao = rs.getString("descricao");
        String categoria = rs.getString("categoria");
        BigDecimal preco = rs.getBigDecimal("preco");
        BigDecimal precoPromocional = rs.getBigDecimal("preco_promocional");

        return  new ItemCardapio(id, nome, descricao, ItemCardapio.CategoriaCardapio.valueOf(categoria), preco, precoPromocional);
    }

    @Override
    public boolean removeItemCardapio(Long id) {
        String sql = "DELETE FROM ITEM_CARDAPIO WHERE id = ?;";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setLong(1, id);
            ps.execute();

            boolean sucesso = ps.getUpdateCount() > 0;
            return sucesso;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean alteraPrecoItemCardapio(Long id, BigDecimal novoPreco) {
        String sql = "UPDATE ITEM_CARDAPIO SET preco = ? WHERE id = ?;";

        try (Connection connection = DatabaseConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            
            ps.setBigDecimal(1, novoPreco);
            ps.setLong(2, id);
            ps.execute();

            boolean sucesso = ps.getUpdateCount() > 0;
            return sucesso;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


}
