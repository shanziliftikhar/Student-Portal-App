package com.example.studentportal.model;

public class AttendanceRow {
    public String subjectName;
    public int attended;
    public int total;

    public AttendanceRow(String subjectName, int attended, int total) {
        this.subjectName = subjectName;
        this.attended = attended;
        this.total = total;
    }

    public int percentage() {
        if (total <= 0) return 0;
        return (int) Math.round((attended * 100.0) / total);
    }
}
