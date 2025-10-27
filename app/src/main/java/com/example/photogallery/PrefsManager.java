package com.example.photogallery;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsManager {
    private final SharedPreferences prefs;
    private static final String PREF_NAME = "photo_gallery_prefs";

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setFavorite(int imageId, boolean isFav) {
        prefs.edit().putBoolean("fav_" + imageId, isFav).apply();
    }

    public boolean isFavorite(int imageId) {
        return prefs.getBoolean("fav_" + imageId, false);
    }
}
