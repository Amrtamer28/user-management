package com.usermanagement.Users.repository;

import com.usermanagement.Users.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public void addNewUser(User user) {
        String sql = "INSERT INTO users (first_name, last_name, username, password, email, phone_number) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), user.getEmail(), user.getPhoneNumber());

    }

    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id = ? AND is_deleted = FALSE";
        List<User> users = jdbcTemplate.query(sql, new UserRowMapper(), id);
        return users.isEmpty() ? null : users.get(0);
    }
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ? AND is_deleted = FALSE";
        List<User> users = jdbcTemplate.query(sql, new UserRowMapper(), username);
        return users.isEmpty() ? null : users.get(0);
    }

    public void updateUser(User user) {
        String sql = "UPDATE users SET first_name=?, last_name=?, username=?, password=?, email=?, phone_number=? WHERE id=?";
        jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), user.getEmail(), user.getPhoneNumber(), user.getId());
    }

    public void deleteUser(int id) {
        String sql = "UPDATE users SET is_deleted = TRUE WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public List<User> getAllUsers() {
        String sql = "SELECT * FROM users WHERE is_deleted = FALSE";
        return jdbcTemplate.query(sql, new UserRowMapper());
    }

    public User login(String username, String password) {
        User user = getUserByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid username or password");
        }
        return user;
    }
}