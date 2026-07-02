package com.example.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(entity ember) {
        String sql = "INSERT INTO emberTest(empid, tranId, name, tran_date) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                ember.getEmpId(),
                ember.getTranId(),
                ember.getName(),
                java.sql.Date.valueOf(ember.getTran_date()));
    }

    public List<entity> findAll() {
        String sql = "SELECT empid, tranId, name, tran_date FROM emberTest";
        return jdbcTemplate.query(sql, new EntityRowMapper());
    }

    private static class EntityRowMapper implements RowMapper<entity> {
        @Override
        public entity mapRow(ResultSet rs, int rowNum) throws SQLException {
            entity ember = new entity();
            ember.setEmpId(rs.getLong("empid"));
            ember.setTranId(rs.getLong("tranId"));
            ember.setName(rs.getString("name"));
            ember.setTran_date(rs.getDate("tran_date").toLocalDate());
            return ember;
        }
    }
}
