package com.exam.playerevaluation.dao;

import com.exam.playerevaluation.model.PlayerIndex;
import com.exam.playerevaluation.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlayerIndexDAO {
    
    public List<PlayerIndex> getAllPlayerIndices() {
        List<PlayerIndex> playerIndices = new ArrayList<>();
        String sql = "SELECT pi.id, pi.player_id, pi.index_id, pi.value, " +
                     "p.name as player_name, p.age as player_age, i.name as index_name " +
                     "FROM player_index pi " +
                     "INNER JOIN player p ON pi.player_id = p.player_id " +
                     "INNER JOIN indexer i ON pi.index_id = i.index_id " +
                     "ORDER BY pi.id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                PlayerIndex playerIndex = new PlayerIndex();
                playerIndex.setId(rs.getInt("id"));
                playerIndex.setPlayerId(rs.getInt("player_id"));
                playerIndex.setIndexId(rs.getInt("index_id"));
                playerIndex.setValue(rs.getFloat("value"));
                playerIndex.setPlayerName(rs.getString("player_name"));
                playerIndex.setPlayerAge(rs.getString("player_age"));
                playerIndex.setIndexName(rs.getString("index_name"));
                playerIndices.add(playerIndex);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return playerIndices;
    }
    
    public PlayerIndex getPlayerIndexById(Integer id) {
        String sql = "SELECT pi.id, pi.player_id, pi.index_id, pi.value, " +
                     "p.name as player_name, p.age as player_age, i.name as index_name " +
                     "FROM player_index pi " +
                     "INNER JOIN player p ON pi.player_id = p.player_id " +
                     "INNER JOIN indexer i ON pi.index_id = i.index_id " +
                     "WHERE pi.id = ?";
        PlayerIndex playerIndex = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    playerIndex = new PlayerIndex();
                    playerIndex.setId(rs.getInt("id"));
                    playerIndex.setPlayerId(rs.getInt("player_id"));
                    playerIndex.setIndexId(rs.getInt("index_id"));
                    playerIndex.setValue(rs.getFloat("value"));
                    playerIndex.setPlayerName(rs.getString("player_name"));
                    playerIndex.setPlayerAge(rs.getString("player_age"));
                    playerIndex.setIndexName(rs.getString("index_name"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return playerIndex;
    }
    
    public Integer insertPlayerIndex(PlayerIndex playerIndex) {
        String sql = "INSERT INTO player_index (player_id, index_id, value) VALUES (?, ?, ?)";
        Integer generatedId = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            ps.setInt(1, playerIndex.getPlayerId());
            ps.setInt(2, playerIndex.getIndexId());
            ps.setFloat(3, playerIndex.getValue());
            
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
    
    public boolean updatePlayerIndex(PlayerIndex playerIndex) {
        String sql = "UPDATE player_index SET player_id = ?, index_id = ?, value = ? WHERE id = ?";
        boolean success = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, playerIndex.getPlayerId());
            ps.setInt(2, playerIndex.getIndexId());
            ps.setFloat(3, playerIndex.getValue());
            ps.setInt(4, playerIndex.getId());
            
            int affectedRows = ps.executeUpdate();
            success = affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return success;
    }
    
    public boolean deletePlayerIndex(Integer id) {
        String sql = "DELETE FROM player_index WHERE id = ?";
        boolean success = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int affectedRows = ps.executeUpdate();
            success = affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return success;
    }
}
