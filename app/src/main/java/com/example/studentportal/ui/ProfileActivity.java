package com.example.studentportal.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.studentportal.R;
import com.example.studentportal.util.Prefs;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Toolbar toolbar = findViewById(R.id.toolbarProfile);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Prefs prefs = new Prefs(this);

        ((TextView) findViewById(R.id.tvProfName)).setText(prefs.getUserName());
        ((TextView) findViewById(R.id.tvProfEmail)).setText(prefs.getUserEmail());
        ((TextView) findViewById(R.id.tvProfId)).setText(String.valueOf(prefs.getUserId()));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
