package com.example.studentportal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;
import com.example.studentportal.adapter.SubjectAdapter;
import com.example.studentportal.data.DBHelper;
import com.example.studentportal.model.Subject;
import com.example.studentportal.util.Prefs;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class SubjectsActivity extends AppCompatActivity {

    private DBHelper db;
    private Prefs prefs;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subjects);

        db = new DBHelper(this);
        prefs = new Prefs(this);

        Toolbar toolbar = findViewById(R.id.toolbarSubjects);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rv = findViewById(R.id.rvSubjects);
        rv.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAddSubject);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddSubjectActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Subject> subjects = db.getSubjects(prefs.getUserId());
        rv.setAdapter(new SubjectAdapter(subjects));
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
