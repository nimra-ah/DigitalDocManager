package com.example.loginpage; // change to your package name

public class Document {

    private final int id;
    private final String name;
    private final String type;
    private final String date;
    private final boolean favorite;
    private final boolean trashed;

    public Document(int id, String name, String type, String date,
                    boolean favorite, boolean trashed) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.date = date;
        this.favorite = favorite;
        this.trashed = trashed;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getDate() { return date; }
    public boolean isFavorite() { return favorite; }
    public boolean isTrashed() { return trashed; }
}