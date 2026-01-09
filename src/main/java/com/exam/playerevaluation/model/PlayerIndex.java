package com.exam.playerevaluation.model;

public class PlayerIndex {
    private Integer id;
    private Integer playerId;
    private Integer indexId;
    private Float value;
    private String playerName;
    private String playerAge;
    private String indexName;
    
    public PlayerIndex() {
    }
    
    public PlayerIndex(Integer id, Integer playerId, Integer indexId, Float value) {
        this.id = id;
        this.playerId = playerId;
        this.indexId = indexId;
        this.value = value;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getPlayerId() {
        return playerId;
    }
    
    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }
    
    public Integer getIndexId() {
        return indexId;
    }
    
    public void setIndexId(Integer indexId) {
        this.indexId = indexId;
    }
    
    public Float getValue() {
        return value;
    }
    
    public void setValue(Float value) {
        this.value = value;
    }
    
    public String getPlayerName() {
        return playerName;
    }
    
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    
    public String getPlayerAge() {
        return playerAge;
    }
    
    public void setPlayerAge(String playerAge) {
        this.playerAge = playerAge;
    }
    
    public String getIndexName() {
        return indexName;
    }
    
    public void setIndexName(String indexName) {
        this.indexName = indexName;
    }
}
