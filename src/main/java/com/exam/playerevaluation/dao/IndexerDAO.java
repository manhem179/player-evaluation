package com.exam.playerevaluation.dao;

import com.exam.playerevaluation.model.Indexer;
import com.exam.playerevaluation.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IndexerDAO {
    
    public List<Indexer> getAllIndexers() {
        List<Indexer> indexers = new ArrayList<>();
        String sql = "SELECT * FROM indexer";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Indexer indexer = new Indexer();
                indexer.setIndexId(rs.getInt("index_id"));
                indexer.setName(rs.getString("name"));
                indexer.setValueMin(rs.getFloat("valueMin"));
                indexer.setValueMax(rs.getFloat("valueMax"));
                indexers.add(indexer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return indexers;
    }
    
    public Indexer getIndexerById(Integer id) {
        String sql = "SELECT * FROM indexer WHERE index_id = ?";
        Indexer indexer = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    indexer = new Indexer();
                    indexer.setIndexId(rs.getInt("index_id"));
                    indexer.setName(rs.getString("name"));
                    indexer.setValueMin(rs.getFloat("valueMin"));
                    indexer.setValueMax(rs.getFloat("valueMax"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return indexer;
    }
    
    public Indexer getIndexerByName(String name) {
        String sql = "SELECT * FROM indexer WHERE name = ?";
        Indexer indexer = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    indexer = new Indexer();
                    indexer.setIndexId(rs.getInt("index_id"));
                    indexer.setName(rs.getString("name"));
                    indexer.setValueMin(rs.getFloat("valueMin"));
                    indexer.setValueMax(rs.getFloat("valueMax"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return indexer;
    }
}
