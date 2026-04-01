package com.mphasis.springjdbcapp.repository;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.mphasis.springjdbcapp.model.Product;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<Product> productMapper = (rs, rowNum) ->
        new Product(rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"));

    @Override
    public int save(Product product) {
        String sql = "INSERT INTO products(name, price, quantity) VALUES(?,?,?)";
        return jdbcTemplate.update(sql, product.getName(), product.getPrice(), product.getQuantity());
    }

    @Override
    public Product findById(int id) {
        String sql = "SELECT * FROM products WHERE id=?";
        return jdbcTemplate.queryForObject(sql, productMapper, id);
    }

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM products";
        return jdbcTemplate.query(sql, productMapper);
    }

    @Override
    public int update(Product product) {
        String sql = "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";
        return jdbcTemplate.update(sql, product.getName(), product.getPrice(), product.getQuantity(), product.getId());
    }

    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM products WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Product> findByName(String name) {
        String sql = "SELECT * FROM products WHERE name LIKE ?";
        return jdbcTemplate.query(sql, productMapper, "%" + name + "%");
    }
}
