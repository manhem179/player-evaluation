package com.exam.playerevaluation.dao;

import com.exam.playerevaluation.model.Player;
import com.exam.playerevaluation.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerDAO {
    
    public Player findPlayerByNameAndAge(String name, String age) {
        String sql = "SELECT * FROM player WHERE name = ? AND age = ?";
        Player player = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            ps.setString(2, age);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    player = new Player();
                    player.setPlayerId(rs.getInt("player_id"));
                    player.setName(rs.getString("name"));
                    player.setFullName(rs.getString("full_name"));
                    player.setAge(rs.getString("age"));
                    player.setIndexId(rs.getInt("index_id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return player;
    }
    
    public Integer insertPlayer(Player player) {
        String sql = "INSERT INTO player (name, full_name, age, index_id) VALUES (?, ?, ?, ?)";
        Integer generatedId = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, player.getName());
            ps.setString(2, player.getFullName());
            ps.setString(3, player.getAge());
            ps.setInt(4, player.getIndexId());
            
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return generatedId;
    }
}
