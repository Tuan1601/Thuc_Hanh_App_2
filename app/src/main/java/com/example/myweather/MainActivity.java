package com.example.myweather;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {
    private EditText cityInput;
    private Button searchButton;
    private ProgressBar progressBar;
    private TextView temperatureText, descriptionText, humidityText, windSpeedText, feelsLikeText, pressureText, cityNameText;
    private WeatherService weatherService;
    private String currentCity = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        cityInput = findViewById(R.id.cityInput);
        searchButton = findViewById(R.id.searchButton);
        progressBar = findViewById(R.id.progressBar);
        temperatureText = findViewById(R.id.temperatureText);
        descriptionText = findViewById(R.id.descriptionText);
        humidityText = findViewById(R.id.humidityText);
        windSpeedText = findViewById(R.id.windSpeedText);
        feelsLikeText = findViewById(R.id.feelsLikeText);
        pressureText = findViewById(R.id.pressureText);
        cityNameText = findViewById(R.id.cityNameText);

        weatherService = new WeatherService();

        searchButton.setOnClickListener(v -> {
            String city = cityInput.getText().toString().trim();
            if (!city.isEmpty()) {
                searchWeather(city);
            } else {
                Toast.makeText(MainActivity.this, "Vui lòng nhập tên thành phố", Toast.LENGTH_SHORT).show();
            }
        });

        // Mặc định hiển thị Hà Nội
        searchWeather("Hanoi");
    }

    private void searchWeather(String city) {
        progressBar.setVisibility(android.view.View.VISIBLE);
        searchButton.setEnabled(false);

        weatherService.getWeatherByCity(city, new WeatherService.WeatherCallback() {
            @Override
            public void onSuccess(WeatherData data) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(android.view.View.GONE);
                    searchButton.setEnabled(true);
                    currentCity = city;
                    displayWeatherData(data);
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(android.view.View.GONE);
                    searchButton.setEnabled(true);
                    Toast.makeText(MainActivity.this, error, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void displayWeatherData(WeatherData data) {
        cityNameText.setText(data.getCityName() + ", " + data.getCountry());
        temperatureText.setText(String.format("%.0f°C", data.getTemperature()));
        descriptionText.setText(data.getDescription());
        humidityText.setText(String.format("Độ ẩm: %d%%", data.getHumidity()));
        windSpeedText.setText(String.format("Gió: %.1f m/s", data.getWindSpeed()));
        feelsLikeText.setText(String.format("Cảm giác như: %.0f°C", data.getFeelsLike()));
        pressureText.setText(String.format("Áp suất: %d hPa", data.getPressure()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (id == R.id.action_city_list) {
            Intent intent = new Intent(MainActivity.this, CitySelectionActivity.class);
            startActivityForResult(intent, 100);
            return true;
        } else if (id == R.id.action_detail) {
            if (!currentCity.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, WeatherDetailActivity.class);
                intent.putExtra("city", currentCity);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Vui lòng chọn thành phố trước", Toast.LENGTH_SHORT).show();
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            String selectedCity = data.getStringExtra("selectedCity");
            if (selectedCity != null) {
                cityInput.setText(selectedCity);
                searchWeather(selectedCity);
            }
        }
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Giới thiệu ứng dụng")
                .setMessage("🌤 MyWeather - Ứng dụng xem thời tiết offline\n\n" +
                        "Phiên bản: 1.1 (Không cần Internet)\n\n" +
                        "Chức năng:\n" +
                        "• Xem thời tiết hiện tại\n" +
                        "• Tự động đổi trạng thái sáng / trưa / tối\n" +
                        "• Tìm kiếm theo thành phố\n" +
                        "• Xem chi tiết thời tiết\n" +
                        "• Danh sách thành phố phổ biến")
                .setPositiveButton("Đóng", null)
                .show();
    }
}
