package com.exam.playerevaluation.model;

public class Indexer {
    private Integer indexId;
    private String name;
    private Float valueMin;
    private Float valueMax;
    
    public Indexer() {
    }
    
    public Indexer(Integer indexId, String name, Float valueMin, Float valueMax) {
        this.indexId = indexId;
        this.name = name;
        this.valueMin = valueMin;
        this.valueMax = valueMax;
    }
    
    public Integer getIndexId() {
        return indexId;
    }
    
    public void setIndexId(Integer indexId) {
        this.indexId = indexId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Float getValueMin() {
        return valueMin;
    }
    
    public void setValueMin(Float valueMin) {
        this.valueMin = valueMin;
    }
    
    public Float getValueMax() {
        return valueMax;
    }
    
    public void setValueMax(Float valueMax) {
        this.valueMax = valueMax;
    }
}
