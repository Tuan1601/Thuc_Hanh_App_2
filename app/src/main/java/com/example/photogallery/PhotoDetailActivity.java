package com.example.photogallery;

import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.AppCompatActivity;

public class PhotoDetailActivity extends AppCompatActivity {

    private ImageSwitcher imageSwitcher;
    private TextView txtTitle;
    private ImageButton btnPrev, btnNext, btnFav, btnPlay;
    private int[] imageIds = {
            R.drawable.photo1, R.drawable.photo2, R.drawable.photo3,
            R.drawable.photo4, R.drawable.photo5, R.drawable.photo6
    };
    private String[] imageNames = {
            "Cảnh đẹp 1", "Cảnh đẹp 2", "Cảnh đẹp 3",
            "Cảnh đẹp 4", "Cảnh đẹp 5", "Cảnh đẹp 6"
    };
    private int currentIndex;
    private PrefsManager prefs;
    private Handler handler = new Handler();
    private boolean isSlideshowRunning = false;

    private final Runnable slideshowRunnable = new Runnable() {
        @Override
        public void run() {
            nextImage();
            handler.postDelayed(this, 2500); // chuyển ảnh sau 2.5 giây
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_detail);

        prefs = new PrefsManager(this);

        currentIndex = getIntent().getIntExtra("position", 0);

        imageSwitcher = findViewById(R.id.imageSwitcher);
        txtTitle = findViewById(R.id.txtTitle);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnFav = findViewById(R.id.btnFav);
        btnPlay = findViewById(R.id.btnPlay);

        imageSwitcher.setFactory((ViewSwitcher.ViewFactory) () -> {
            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        });

        imageSwitcher.setInAnimation(AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left));
        imageSwitcher.setOutAnimation(AnimationUtils.loadAnimation(this, android.R.anim.slide_out_right));

        showImage();

        btnNext.setOnClickListener(v -> nextImage());
        btnPrev.setOnClickListener(v -> prevImage());

        btnFav.setOnClickListener(v -> {
            boolean fav = !prefs.isFavorite(imageIds[currentIndex]);
            prefs.setFavorite(imageIds[currentIndex], fav);
            btnFav.setImageResource(fav ? R.drawable.heart_filled : R.drawable.heart_outline);
        });

        btnPlay.setOnClickListener(v -> {
            if (isSlideshowRunning) {
                stopSlideshow();
            } else {
                startSlideshow();
            }
        });
    }

    private void showImage() {
        imageSwitcher.setImageResource(imageIds[currentIndex]);
        txtTitle.setText(imageNames[currentIndex]);
        btnFav.setImageResource(prefs.isFavorite(imageIds[currentIndex]) ?
                R.drawable.heart_filled : R.drawable.heart_outline);
    }

    private void nextImage() {
        currentIndex = (currentIndex + 1) % imageIds.length;
        showImage();
    }

    private void prevImage() {
        currentIndex = (currentIndex - 1 + imageIds.length) % imageIds.length;
        showImage();
    }

    private void startSlideshow() {
        isSlideshowRunning = true;
        handler.post(slideshowRunnable);
        btnPlay.setImageResource(android.R.drawable.ic_media_pause);
    }

    private void stopSlideshow() {
        isSlideshowRunning = false;
        handler.removeCallbacks(slideshowRunnable);
        btnPlay.setImageResource(android.R.drawable.ic_media_play);
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopSlideshow();
    }
}
