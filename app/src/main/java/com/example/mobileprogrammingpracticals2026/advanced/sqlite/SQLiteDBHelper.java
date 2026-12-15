package com.example.mobileprogrammingpracticals2026.advanced.sqlite;

import android.content.Context;

import java.util.ArrayList;

public class SQLiteDBHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "subject_db";
    private final String TABLE_NAME = "subjects";

    public SQLiteDBHelper(Context context) {

    }

    //Handle CRUD operation - Create | Read | Update | Delete
    public void add(Subject subject) {

    }

    public Subject fetchById(int id) {
        return new Subject(1, "",1);
    }

    public ArrayList<Subject> fetchList() {
        ArrayList<Subject> subjectList = new ArrayList<>();

        return subjectList;
    }

    public void update(Subject subject) {

    }

    public void delete(int id) {

    }

}
