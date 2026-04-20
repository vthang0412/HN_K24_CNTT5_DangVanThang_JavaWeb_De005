package com.hackathon.model;

import jakarta.validation.constraints.*;

public class Attraction {

    private int id;
    @NotBlank(message = "Không được để trống")
    @Size(min = 10, max = 200, message = "Tên phải từ 10-200 ký tự")
    private String name;
    @NotBlank(message = "Không được bỏ trống hoặc chỉ có khoảng trắng")
    private String location;
    private String description;
    @NotNull(message = "Không được để trống")
    @DecimalMin(value = "1.0", message = "Rating phải >= 1")
    @DecimalMax(value = "5.0", message = "Rating phải <= 5")
    private Double rating;
    private String coverImage;

    public Attraction() {}

    public Attraction(int id, String name, String location, String description, Double rating, String coverImage) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.coverImage = coverImage;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
}