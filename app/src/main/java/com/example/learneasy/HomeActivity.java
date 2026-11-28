package com.example.learneasy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

public class HomeActivity extends Activity {

    private static final String PREFS_NAME = "UserPreferences";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_TEXT_SIZE = "text_size";

    @Override
    protected void attachBaseContext(Context base) {
        SharedPreferences prefs = base.getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String language = prefs.getString(KEY_LANGUAGE, "en");

        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);

        super.attachBaseContext(base.createConfigurationContext(config));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String size = preferences.getString(KEY_TEXT_SIZE, "Medium");
        applyTextSize(size);

        Button settingsButton = findViewById(R.id.settingsButton);
        settingsButton.setOnClickListener(view -> {
            startActivity(new Intent(HomeActivity.this, MainActivity.class));
        });
    }

    private void applyTextSize(String size) {
        int bodySize = 18;

        if (size.equals("Small")) {
            bodySize = 14;
        } else if (size.equals("Large")) {
            bodySize = 24;
        }

        int[] bodyIds = {
                R.id.lessonBody1,
                R.id.lessonBody2,
                R.id.lessonBody3
        };

        int[] titleIds = {
                R.id.homeTitle,
                R.id.lessonTitle1,
                R.id.lessonTitle2,
                R.id.lessonTitle3
        };

        for (int id : bodyIds) {
            TextView textView = findViewById(id);
            textView.setTextSize(bodySize);
        }

        for (int id : titleIds) {
            TextView textView = findViewById(id);
            textView.setTextSize(bodySize + 2);
        }
    }
}
