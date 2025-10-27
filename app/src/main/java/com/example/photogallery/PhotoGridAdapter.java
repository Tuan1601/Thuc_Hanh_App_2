package com.example.photogallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class PhotoGridAdapter extends BaseAdapter {
    private Context context;
    private int[] imageIds;
    private String[] imageNames;
    private PrefsManager prefs;

    public PhotoGridAdapter(Context context, int[] imageIds, String[] imageNames) {
        this.context = context;
        this.imageIds = imageIds;
        this.imageNames = imageNames;
        this.prefs = new PrefsManager(context);
    }

    @Override
    public int getCount() {
        return imageIds.length;
    }

    @Override
    public Object getItem(int position) {
        return imageIds[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_photo_grid, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.imageView);
        TextView textView = convertView.findViewById(R.id.textView);
        ImageView heartIcon = convertView.findViewById(R.id.heartIcon);

        imageView.setImageResource(imageIds[position]);
        textView.setText(imageNames[position]);

        boolean isFav = prefs.isFavorite(imageIds[position]);
        heartIcon.setImageResource(isFav ? R.drawable.heart_filled : R.drawable.heart_outline);

        heartIcon.setOnClickListener(v -> {
            boolean favNow = !prefs.isFavorite(imageIds[position]);
            prefs.setFavorite(imageIds[position], favNow);
            heartIcon.setImageResource(favNow ? R.drawable.heart_filled : R.drawable.heart_outline);
        });

        return convertView;
    }
}
