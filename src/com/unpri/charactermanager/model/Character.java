package com.unpri.charactermanager.model;

public class Character {

    // static: satu nilai milik class, dibagi oleh semua objek
    private static int totalCharacterCreated = 0;

    private String name;
    private CharacterType type;
    private int level;

    public Character(String name, CharacterType type, int level) {
        this.name = name;
        this.type = type;
        this.level = level;
        totalCharacterCreated++;
    }

    
    public Character(Character other) {
        this(other.name, other.type, other.level);
    }

    public String getName() { return name; }
    public CharacterType getType() { return type; }
    public int getLevel() { return level; }

    public void setName(String name) { this.name = name; }
    public void setLevel(int level) { this.level = level; }

    public static int getTotalCharacterCreated() { return totalCharacterCreated; }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Character other = (Character) obj;
        return name != null && name.equalsIgnoreCase(other.name);
    }

    
    @Override
    public int hashCode() {
        return name == null ? 0 : name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + type + ", Lv." + level + ")";
    }
}
