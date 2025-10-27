package com.example.myweather;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class WeatherDetailActivity extends AppCompatActivity {
    private TextView cityNameText, temperatureText, descriptionText, feelsLikeText, minTempText, maxTempText,
            humidityText, pressureText, windSpeedText, windDegText, visibilityText, cloudsText, sunriseText, sunsetText;
    private ImageView weatherIcon;
    private ProgressBar progressBar;
    private WeatherService weatherService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Chi tiết thời tiết");
        }

        initViews();
        weatherService = new WeatherService();

        String city = getIntent().getStringExtra("city");
        if (city != null) loadWeatherDetail(city);
    }

    private void initViews() {
        cityNameText = findViewById(R.id.cityNameText);
        temperatureText = findViewById(R.id.temperatureText);
        descriptionText = findViewById(R.id.descriptionText);
        feelsLikeText = findViewById(R.id.feelsLikeText);
        minTempText = findViewById(R.id.minTempText);
        maxTempText = findViewById(R.id.maxTempText);
        humidityText = findViewById(R.id.humidityText);
        pressureText = findViewById(R.id.pressureText);
        windSpeedText = findViewById(R.id.windSpeedText);
        windDegText = findViewById(R.id.windDegText);
        visibilityText = findViewById(R.id.visibilityText);
        cloudsText = findViewById(R.id.cloudsText);
        sunriseText = findViewById(R.id.sunriseText);
        sunsetText = findViewById(R.id.sunsetText);
        weatherIcon = findViewById(R.id.weatherIcon);
        progressBar = findViewById(R.id.progressBar);
    }

    private void loadWeatherDetail(String city) {
        progressBar.setVisibility(View.VISIBLE);
        weatherService.getWeatherByCity(city, new WeatherService.WeatherCallback() {
            @Override
            public void onSuccess(WeatherData data) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    displayWeatherDetail(data);
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(WeatherDetailActivity.this, error, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void displayWeatherDetail(WeatherData data) {
        cityNameText.setText(data.getCityName() + ", " + data.getCountry());
        temperatureText.setText(String.format("%.0f°C", data.getTemperature()));
        descriptionText.setText(data.getDescription());
        feelsLikeText.setText(String.format("Cảm giác như: %.0f°C", data.getFeelsLike()));
        minTempText.setText(String.format("Min: %.0f°C", data.getMinTemp()));
        maxTempText.setText(String.format("Max: %.0f°C", data.getMaxTemp()));
        humidityText.setText(String.format("Độ ẩm: %d%%", data.getHumidity()));
        pressureText.setText(String.format("Áp suất: %d hPa", data.getPressure()));
        windSpeedText.setText(String.format("Tốc độ gió: %.1f m/s", data.getWindSpeed()));
        windDegText.setText(String.format("Hướng gió: %d°", data.getWindDeg()));
        visibilityText.setText(String.format("Tầm nhìn: %d m", data.getVisibility()));
        cloudsText.setText(String.format("Mây: %d%%", data.getClouds()));
        sunriseText.setText("Bình minh: " + data.getSunriseTime());
        sunsetText.setText("Hoàng hôn: " + data.getSunsetTime());
        weatherIcon.setVisibility(View.GONE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
