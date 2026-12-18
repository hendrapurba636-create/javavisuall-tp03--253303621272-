package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters = new ArrayList<>();

    
    public boolean addCharacter(Character c) {
        if (c == null || characters.contains(c)) {
            return false;
        }
        characters.add(c);
        return true;
    }

    
    public Character findByName(String name) {
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    
    public boolean removeCharacter(String name) {
        Character found = findByName(name);
        return found != null && characters.remove(found);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (Character c : characters) {
            sum += c.getLevel();
        }
        return (double) sum / characters.size();
    }

    
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();
        for (Character c : characters) {
            if (c.getType() == type) {
                result.add(c);
            }
        }
        return result;
    }

 

    /**
     * Mengganti nama karakter dengan validasi bentrok nama.
     *
     * @param oldName 
     * @param newName 
     * @return 
     *         
     */
    public boolean renameCharacter(String oldName, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        Character target = findByName(oldName);
        if (target == null) {
            return false;
        }
        Character existing = findByName(newName);
        if (existing != null && existing != target) {
            return false; // bentrok dengan karakter lain
        }
        target.setName(newName.trim());
        return true;
    }
}
