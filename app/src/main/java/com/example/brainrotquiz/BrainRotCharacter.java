package com.example.brainrotquiz;

public class BrainRotCharacter {
    private String id;
    private String name;
    private boolean popular;
    private String emoji;

    public void setId(String id) {
        this.id = id;
    }
    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPopular(boolean popular) {
        this.popular = popular;
    }
    public String getEmoji() {
        return emoji;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public boolean isPopular() {
        return popular;
    }
}
