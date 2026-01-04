package com.example.studentportal.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.studentportal.R;
import com.example.studentportal.data.DBHelper;
import com.example.studentportal.util.Prefs;

public class AddSubjectActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_subject);

        Toolbar toolbar = findViewById(R.id.toolbarAddSubject);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        DBHelper db = new DBHelper(this);
        Prefs prefs = new Prefs(this);

        EditText etName = findViewById(R.id.etSubName);
        EditText etCode = findViewById(R.id.etSubCode);
        Button btnSave = findViewById(R.id.btnSaveSubject);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String code = etCode.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(code)) {
                Toast.makeText(this, "Enter subject name and code", Toast.LENGTH_SHORT).show();
                return;
            }

            long id = db.addSubject(prefs.getUserId(), name, code);
            if (id > 0) {
                Toast.makeText(this, "Subject added", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to add", Toast.LENGTH_SHORT).show();
            }
        });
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
