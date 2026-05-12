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
}
