package com.example.photogallery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int[] imageIds = {
            R.drawable.photo1, R.drawable.photo2, R.drawable.photo3,
            R.drawable.photo4, R.drawable.photo5, R.drawable.photo6
    };

    String[] imageNames = {
            "Cảnh đẹp 1", "Cảnh đẹp 2", "Cảnh đẹp 3",
            "Cảnh đẹp 4", "Cảnh đẹp 5", "Cảnh đẹp 6"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        GridView gridView = findViewById(R.id.gridView);
        PhotoGridAdapter adapter = new PhotoGridAdapter(this, imageIds, imageNames);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((AdapterView<?> parent, android.view.View view, int position, long id) -> {
            Intent intent = new Intent(MainActivity.this, PhotoDetailActivity.class);
            intent.putExtra("position", position);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}
