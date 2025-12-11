package com.example.lr8.model;

import com.google.gson.annotations.SerializedName;

public class DirectionResponse {
    @SerializedName("specialty_name")
    private String name;

    public DirectionResponse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
