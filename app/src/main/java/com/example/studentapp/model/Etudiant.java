package com.example.studentapp.model;

public class Etudiant {
    private int id;
    private String last_name, first_name, residence, genre;

    public Etudiant() {}

    public int getId()           { return id; }
    public String getLastName()  { return last_name; }
    public String getFirstName() { return first_name; }
    public String getResidence() { return residence; }
    public String getGenre()     { return genre; }

    @Override
    public String toString() {
        return first_name + " " + last_name + " | " + residence;
    }
}
