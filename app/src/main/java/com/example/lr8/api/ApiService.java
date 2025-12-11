package com.example.lr8.api;

import com.example.lr8.model.DirectionResponse;
import com.example.lr8.model.ScoreRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ApiService {

    // Определяем метод POST для отправки баллов и получения направлений
    @Headers("Content-Type: application/json")
    @POST("ege-calc/json")
    Call<List<DirectionResponse>> getRecommendedDirections(@Body ScoreRequest requestBody);
}
