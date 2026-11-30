package com.example.usernavigation;

public class FootballItem {
    private int id;
    private String name;
    private int category; // 0: Club, 1: Player, 2: Stadium
    private int year; // Founding year / Birth year / Opening year
    private String description;
    private boolean favorite;

    public FootballItem(int id, String name, int category, int year, String description, boolean favorite) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.year = year;
        this.description = description;
        this.favorite = favorite;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCategory() { return category; }
    public int getYear() { return year; }
    public String getDescription() { return description; }
    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
}
