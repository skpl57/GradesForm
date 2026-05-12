package com.example.formularzocen;

public class Grade {
    private int gradeNumber;
    private boolean isValuable;
    private int weight;
    private String category;

    public Grade(int gradeNumber, boolean isValuable, int weight, String category) {
        this.gradeNumber = gradeNumber;
        this.isValuable = isValuable;
        this.weight = weight;
        this.category = category;
    }

    @Override
    public String toString() {
        return
                "\nOcena: " + gradeNumber +
                (isValuable ? "\nLiczy się do średniej" : "\nNie liczy się do średniej") +
                "\nWaga: " + weight +
                "\nKategoria: " + category;
    }

    public int getGradeNumber() {
        return gradeNumber;
    }

    public boolean isValuable() {
        return isValuable;
    }

    public int getWeight() {
        return weight;
    }
}
