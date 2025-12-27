package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Rating {
    @Id
    private Long ratingId;
    private int score;
    private Long userId;
    private Long productId;
    public Rating() {
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

}
