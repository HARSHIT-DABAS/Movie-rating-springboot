package com.example.moviereview.model;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;
    private int rating; // 1–10
    private String review;

    // Constructors
    public Movie() {}

    public Movie(String title, String genre, int rating, String review) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.review = review;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getRating() { return rating; }
    public String getReview() { return review; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setRating(int rating) { this.rating = rating; }
    public void setReview(String review) { this.review = review; }
}
