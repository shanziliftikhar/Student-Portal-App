package com.example.studentportal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;
import com.example.studentportal.adapter.OptionAdapter;
import com.example.studentportal.util.Prefs;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private Prefs prefs;
    private long lastBack = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = new Prefs(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView nav = findViewById(R.id.navView);
        nav.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Header info
        TextView hName = nav.getHeaderView(0).findViewById(R.id.navHeaderName);
        TextView hEmail = nav.getHeaderView(0).findViewById(R.id.navHeaderEmail);
        hName.setText(prefs.getUserName());
        hEmail.setText(prefs.getUserEmail());

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome, " + prefs.getUserName());

        RecyclerView rv = findViewById(R.id.rvOptions);
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        List<OptionAdapter.OptionItem> items = new ArrayList<>();
        items.add(new OptionAdapter.OptionItem(R.drawable.ic_attendance, "Attendance", "View your record", "attendance"));
        items.add(new OptionAdapter.OptionItem(R.drawable.ic_subjects, "Subjects", "All enrolled", "subjects"));
        items.add(new OptionAdapter.OptionItem(R.drawable.ic_profile, "Profile", "Your details", "profile"));
        items.add(new OptionAdapter.OptionItem(R.drawable.ic_logout, "Logout", "Sign out", "logout"));

        OptionAdapter adapter = new OptionAdapter(items, item -> handleAction(item.action));
        rv.setAdapter(adapter);
    }

    private void handleAction(String action) {
        switch (action) {
            case "attendance":
                startActivity(new Intent(this, AttendanceActivity.class));
                break;
            case "subjects":
                startActivity(new Intent(this, SubjectsActivity.class));
                break;
            case "profile":
                startActivity(new Intent(this, ProfileActivity.class));
                break;
            case "logout":
                doLogout();
                break;
        }
    }

    private void doLogout() {
        prefs.clear();
        Intent i = new Intent(this, LoginActivity.class);
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            Toast.makeText(this, "Student Portal (Demo) - Java + XML + SQLite", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_attendance) handleAction("attendance");
        else if (id == R.id.nav_subjects) handleAction("subjects");
        else if (id == R.id.nav_profile) handleAction("profile");
        else if (id == R.id.nav_logout) handleAction("logout");

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastBack < 1500) {
            super.onBackPressed();
        } else {
            lastBack = now;
            Toast.makeText(this, "Press back again to exit", Toast.LENGTH_SHORT).show();
        }
    }
}
