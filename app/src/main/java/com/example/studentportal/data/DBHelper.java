package com.example.studentportal.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.studentportal.model.AttendanceRow;
import com.example.studentportal.model.Subject;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "student_portal.db";
    private static final int DB_VERSION = 1;

    // Tables
    private static final String T_USERS = "users";
    private static final String T_SUBJECTS = "subjects";
    private static final String T_ATTENDANCE = "attendance";

    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + T_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "password TEXT NOT NULL" +
                ")");

        db.execSQL("CREATE TABLE " + T_SUBJECTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER NOT NULL," +
                "name TEXT NOT NULL," +
                "code TEXT NOT NULL," +
                "FOREIGN KEY(user_id) REFERENCES " + T_USERS + "(id)" +
                ")");

        db.execSQL("CREATE TABLE " + T_ATTENDANCE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER NOT NULL," +
                "subject_id INTEGER NOT NULL," +
                "attended INTEGER NOT NULL DEFAULT 0," +
                "total INTEGER NOT NULL DEFAULT 0," +
                "FOREIGN KEY(user_id) REFERENCES " + T_USERS + "(id)," +
                "FOREIGN KEY(subject_id) REFERENCES " + T_SUBJECTS + "(id)" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // simple demo upgrade
        db.execSQL("DROP TABLE IF EXISTS " + T_ATTENDANCE);
        db.execSQL("DROP TABLE IF EXISTS " + T_SUBJECTS);
        db.execSQL("DROP TABLE IF EXISTS " + T_USERS);
        onCreate(db);
    }

    // -------- USERS --------

    public long registerUser(String name, String email, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email.toLowerCase().trim());
        cv.put("password", password);
        return db.insert(T_USERS, null, cv);
    }

    public Cursor login(String email, String password) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT id, name, email FROM " + T_USERS + " WHERE email=? AND password=?",
                new String[]{email.toLowerCase().trim(), password});
    }

    public boolean emailExists(String email) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id FROM " + T_USERS + " WHERE email=?",
                new String[]{email.toLowerCase().trim()});
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    // -------- SUBJECTS --------

    public long addSubject(long userId, String name, String code) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("name", name);
        cv.put("code", code);
        long subjectId = db.insert(T_SUBJECTS, null, cv);

        // Create matching attendance row
        ContentValues a = new ContentValues();
        a.put("user_id", userId);
        a.put("subject_id", subjectId);
        a.put("attended", 0);
        a.put("total", 0);
        db.insert(T_ATTENDANCE, null, a);

        return subjectId;
    }

    public List<Subject> getSubjects(long userId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, name, code FROM " + T_SUBJECTS + " WHERE user_id=? ORDER BY id DESC",
                new String[]{String.valueOf(userId)});
        List<Subject> list = new ArrayList<>();
        while (c.moveToNext()) {
            list.add(new Subject(
                    c.getLong(0),
                    c.getString(1),
                    c.getString(2)
            ));
        }
        c.close();
        return list;
    }

    // -------- ATTENDANCE --------

    public List<AttendanceRow> getAttendance(long userId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT s.name, a.attended, a.total " +
                        "FROM " + T_ATTENDANCE + " a " +
                        "JOIN " + T_SUBJECTS + " s ON s.id=a.subject_id " +
                        "WHERE a.user_id=? " +
                        "ORDER BY s.name ASC",
                new String[]{String.valueOf(userId)}
        );

        List<AttendanceRow> list = new ArrayList<>();
        while (c.moveToNext()) {
            list.add(new AttendanceRow(c.getString(0), c.getInt(1), c.getInt(2)));
        }
        c.close();
        return list;
    }

    public void seedIfEmpty(long userId) {
        // if no subjects, add some demo ones
        if (getSubjects(userId).size() > 0) return;
        addSubject(userId, "Software Engineering", "SE-301");
        addSubject(userId, "Database Systems", "DB-201");
        addSubject(userId, "Mobile App Development", "MAD-401");

        // Set some attendance demo values
        SQLiteDatabase db = getWritableDatabase();
        Cursor c = db.rawQuery(
                "SELECT s.id FROM " + T_SUBJECTS + " s WHERE s.user_id=?",
                new String[]{String.valueOf(userId)}
        );
        int i = 0;
        while (c.moveToNext()) {
            long sid = c.getLong(0);
            int attended = (i == 0) ? 22 : (i == 1) ? 18 : 25;
            int total = (i == 0) ? 28 : (i == 1) ? 24 : 30;
            ContentValues cv = new ContentValues();
            cv.put("attended", attended);
            cv.put("total", total);
            db.update(T_ATTENDANCE, cv, "user_id=? AND subject_id=?",
                    new String[]{String.valueOf(userId), String.valueOf(sid)});
            i++;
        }
        c.close();
    }
}
