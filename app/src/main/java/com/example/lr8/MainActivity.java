package com.example.lr8;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.lr8.api.ApiService; // Импорт из нового пакета api
import com.example.lr8.model.DirectionResponse; // Импорт из пакета model
import com.example.lr8.model.ScoreRequest; // Импорт из пакета model

import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private EditText etRus, etMath, etInform, etSocial, etChemistry, etPhysics, etEng, etGeo;
    private Button btnSend;
    private TextView tvResult;
    private ApiService apiService;
    private static final String BASE_URL = "https://nti.urfu.ru/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRetrofit();
        btnSend.setOnClickListener(v -> validateAndSendRequest());
    }

    private void initViews() {
        etRus = findViewById(R.id.et_rus);
        etMath = findViewById(R.id.et_math);
        etInform = findViewById(R.id.et_inform);
        etSocial = findViewById(R.id.et_social);
        etChemistry = findViewById(R.id.et_chemistry);
        etPhysics = findViewById(R.id.et_physics);
        etEng = findViewById(R.id.et_eng);
        etGeo = findViewById(R.id.et_geo);
        btnSend = findViewById(R.id.btn_send);
        tvResult = findViewById(R.id.tv_result);
    }

    private void setupRetrofit() {
        // Добавляем интерцептор для логирования (помогает при отладке в Logcat)
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);
    }

    private void validateAndSendRequest() {
        String rusStr = etRus.getText().toString().trim();
        String mathStr = etMath.getText().toString().trim();

        // Валидация обязательных полей
        if (TextUtils.isEmpty(rusStr) || TextUtils.isEmpty(mathStr)) {
            Toast.makeText(this, "Баллы по Русскому и Математике обязательны!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Получаем все баллы, если поле пустое, используем 0
            int rus = Integer.parseInt(rusStr);
            int math = Integer.parseInt(mathStr);
            int inform = TextUtils.isEmpty(etInform.getText()) ? 0 : Integer.parseInt(etInform.getText().toString());
            int social = TextUtils.isEmpty(etSocial.getText()) ? 0 : Integer.parseInt(etSocial.getText().toString());
            int chemistry = TextUtils.isEmpty(etChemistry.getText()) ? 0 : Integer.parseInt(etChemistry.getText().toString());
            int physics = TextUtils.isEmpty(etPhysics.getText()) ? 0 : Integer.parseInt(etPhysics.getText().toString());
            int eng = TextUtils.isEmpty(etEng.getText()) ? 0 : Integer.parseInt(etEng.getText().toString());
            int geo = TextUtils.isEmpty(etGeo.getText()) ? 0 : Integer.parseInt(etGeo.getText().toString());

            sendPostRequest(math, inform, social, rus, chemistry, physics, eng, geo);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректные числовые значения баллов", Toast.LENGTH_SHORT).show();
        }
    }

    private void sendPostRequest(int math, int inform, int social, int rus, int chemistry, int physics, int eng, int geo) {
        ScoreRequest requestBody = new ScoreRequest(math, inform, social, rus, chemistry, physics, eng, geo);
        Call<List<DirectionResponse>> call = apiService.getRecommendedDirections(requestBody);

        call.enqueue(new Callback<List<DirectionResponse>>() {
            @Override
            public void onResponse(Call<List<DirectionResponse>> call, Response<List<DirectionResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<DirectionResponse> directions = response.body();
                    displayResults(directions);
                } else {
                    tvResult.setText("Ошибка запроса: " + response.code() + " " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<DirectionResponse>> call, Throwable t) {
                tvResult.setText("Ошибка сети: " + t.getMessage());
                t.printStackTrace();
            }
        });
    }

    private void displayResults(List<DirectionResponse> directions) {
        if (directions.isEmpty()) {
            tvResult.setText("Подходящих направлений не найдено.");
            return;
        }

        StringBuilder resultBuilder = new StringBuilder("Подходящие направления:\n\n");
        for (DirectionResponse direction : directions) {
            resultBuilder.append("* ").append(direction.getName()).append("\n");
        }
        tvResult.setText(resultBuilder.toString());
    }
}
