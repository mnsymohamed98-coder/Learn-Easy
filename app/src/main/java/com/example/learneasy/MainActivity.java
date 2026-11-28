package com.example.learneasy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class MainActivity extends Activity {

    private static final String PREFS_NAME = "UserPreferences";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_TEXT_SIZE = "text_size";

    private SharedPreferences preferences;
    private RadioGroup languageGroup;
    private RadioGroup sizeGroup;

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
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        languageGroup = findViewById(R.id.languageGroup);
        sizeGroup = findViewById(R.id.sizeGroup);

        Button saveButton = findViewById(R.id.saveButton);
        Button homeButton = findViewById(R.id.homeButton);

        loadPreferences();

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                savePreferences();
            }
        });

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, HomeActivity.class));
            }
        });
    }

    private void loadPreferences() {
        String language = preferences.getString(KEY_LANGUAGE, "en");
        String size = preferences.getString(KEY_TEXT_SIZE, "Medium");

        if (language.equals("ar")) {
            languageGroup.check(R.id.arabicRadio);
        } else {
            languageGroup.check(R.id.englishRadio);
        }

        if (size.equals("Small")) {
            sizeGroup.check(R.id.smallRadio);
        } else if (size.equals("Large")) {
            sizeGroup.check(R.id.largeRadio);
        } else {
            sizeGroup.check(R.id.mediumRadio);
        }

        applyTextSize(size);
    }

    private void savePreferences() {
        String language = "en";
        String size = "Medium";

        if (languageGroup.getCheckedRadioButtonId() == R.id.arabicRadio) {
            language = "ar";
        }

        int selectedSize = sizeGroup.getCheckedRadioButtonId();
        if (selectedSize == R.id.smallRadio) {
            size = "Small";
        } else if (selectedSize == R.id.largeRadio) {
            size = "Large";
        }

        String previousLanguage = preferences.getString(KEY_LANGUAGE, "en");

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_LANGUAGE, language);
        editor.putString(KEY_TEXT_SIZE, size);
        editor.apply();

        if (!language.equals(previousLanguage)) {
            recreate();
        } else {
            applyTextSize(size);
            Toast.makeText(this, R.string.settings_saved, Toast.LENGTH_SHORT).show();
        }
    }

    private void applyTextSize(String size) {
        int bodySize = 18;

        if (size.equals("Small")) {
            bodySize = 14;
        } else if (size.equals("Large")) {
            bodySize = 24;
        }

        int[] textIds = {
                R.id.settingsSubtitle,
                R.id.languageLabel,
                R.id.sizeLabel,
                R.id.englishRadio,
                R.id.arabicRadio,
                R.id.smallRadio,
                R.id.mediumRadio,
                R.id.largeRadio
        };

        for (int id : textIds) {
            TextView textView = findViewById(id);
            textView.setTextSize(bodySize);
        }

        TextView title = findViewById(R.id.settingsTitle);
        title.setTextSize(bodySize + 4);
    }
}
