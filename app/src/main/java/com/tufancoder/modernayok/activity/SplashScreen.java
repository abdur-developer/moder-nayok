package com.tufancoder.modernayok.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.others.MyMethod;

public class SplashScreen extends AppCompatActivity {
    ShimmerFrameLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        container = findViewById(R.id.shimmer_view_container);
        container.startShimmer();
        SharedPreferences preferences = getSharedPreferences(getString(R.string.app_name), Context.MODE_PRIVATE);
        final Handler handler = new Handler();
        handler.postDelayed(() -> {
            //Code here

            Intent myIntent;
            if (preferences.contains("id")) {
                MyMethod.ID = preferences.getString("id", "-1");
                myIntent = new Intent(this, DashboardActivity.class);
            } else myIntent = new Intent(this, FirstActivity.class);

            startActivity(myIntent);
            finish();

        }, 1000);
    }
}