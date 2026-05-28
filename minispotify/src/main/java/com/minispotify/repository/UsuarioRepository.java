package com.minispotify.repository;

import com.minispotify.model.Usuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public UsuarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Usuario findByUsername(String username) {
        String sql = "SELECT u.id, u.username, u.password, u.enabled, u.role_id, r.name AS role_name " +
                     "FROM users u JOIN roles r ON u.role_id = r.id " +
                     "WHERE u.username = ?";

        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, username);

        if (rows.isEmpty()) {
            return null;
        }

        Map<String, Object> row = rows.get(0);
        Usuario usuario = new Usuario();
        usuario.setId((Long) row.get("id"));
        usuario.setUsername((String) row.get("username"));
        usuario.setPassword((String) row.get("password"));
        usuario.setEnabled((Boolean) row.get("enabled"));
        usuario.setRoleId((Long) row.get("role_id"));
        usuario.setRoleName((String) row.get("role_name"));
        return usuario;
    }

    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);
        return count != null && count > 0;
    }

    public void save(String username, String password, String roleName) {
        String roleIdSql = "SELECT id FROM roles WHERE name = ?";
        Long roleId = jdbcTemplate.queryForObject(roleIdSql, Long.class, roleName);

        String insertSql = "INSERT INTO users (username, password, enabled, role_id) VALUES (?, ?, true, ?)";
        jdbcTemplate.update(insertSql, username, password, roleId);
    }
}
