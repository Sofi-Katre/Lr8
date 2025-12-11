package com.example.lr8.model;

public class ScoreRequest {
    private int math;
    private int inform;
    private int social;
    private int rus;
    private int chemistry;
    private int physics;
    private int eng;
    private int geo;

    // Добавь этот пустой конструктор (Default constructor)
    public ScoreRequest() {
    }

    // Существующий конструктор
    public ScoreRequest(int math, int inform, int social, int rus, int chemistry, int physics, int eng, int geo) {
        this.math = math;
        this.inform = inform;
        this.social = social;
        this.rus = rus;
        this.chemistry = chemistry;
        this.physics = physics;
        this.eng = eng;
        this.geo = geo;
    }
}
