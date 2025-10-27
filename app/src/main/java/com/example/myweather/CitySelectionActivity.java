package com.example.myweather;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class CitySelectionActivity extends AppCompatActivity {
    private ListView cityListView;
    private String[] cities = {
            "Hanoi",
            "Ho Chi Minh City",
            "Da Nang",
            "Hai Phong",
            "Can Tho",
            "Nha Trang",
            "Hue",
            "Vung Tau",
            "Da Lat",
            "Phu Quoc",
            "Tokyo",
            "Seoul",
            "Bangkok",
            "Singapore",
            "London",
            "Paris",
            "New York",
            "Los Angeles",
            "Sydney",
            "Dubai"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_city_selection);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Chọn thành phố");
        }

        cityListView = findViewById(R.id.cityListView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                cities
        );
        cityListView.setAdapter(adapter);

        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCity = cities[position];
            Intent resultIntent = new Intent();
            resultIntent.putExtra("selectedCity", selectedCity);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
