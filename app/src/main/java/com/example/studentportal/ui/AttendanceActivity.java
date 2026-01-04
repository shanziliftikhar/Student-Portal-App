package com.example.studentportal.ui;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;
import com.example.studentportal.adapter.AttendanceAdapter;
import com.example.studentportal.data.DBHelper;
import com.example.studentportal.util.Prefs;

public class AttendanceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        Toolbar toolbar = findViewById(R.id.toolbarAttendance);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Prefs prefs = new Prefs(this);
        DBHelper db = new DBHelper(this);

        RecyclerView rv = findViewById(R.id.rvAttendance);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new AttendanceAdapter(db.getAttendance(prefs.getUserId())));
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
