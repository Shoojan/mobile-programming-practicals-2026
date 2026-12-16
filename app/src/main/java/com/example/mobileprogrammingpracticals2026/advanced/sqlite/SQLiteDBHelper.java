package com.example.mobileprogrammingpracticals2026.advanced.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class SQLiteDBHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "subject_db";
    private final String TABLE_NAME = "subjects";

    public SQLiteDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /*
        CREATE TABLE tableName (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT,
            color INTEGER
        );
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = " CREATE TABLE " + TABLE_NAME + " (\n" +
                "            id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "            name TEXT,\n" +
                "            color INTEGER\n" +
                "        )";

        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // DROP TABLE IF EXISTS tableName
        String dropTableQuery = "DROP TABLE IF EXISTS " + TABLE_NAME;
        db.execSQL(dropTableQuery);
        this.onCreate(db);
    }

    //Handle CRUD operation - Create | Read | Update | Delete
    public void add(Subject subject) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValue = new ContentValues();
        contentValue.put("name", subject.getName());
        contentValue.put("color", subject.getColor());

        db.insert(TABLE_NAME, null, contentValue);
        db.close();
    }

    public Subject fetchById(int id) {
        return new Subject(1, "", 1);
    }

    public ArrayList<Subject> fetchList() {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<Subject> subjectList = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM "+ TABLE_NAME, null);
        if(cursor != null && cursor.moveToFirst()){
            do{
                Subject subject = new Subject(
                        cursor.getInt(0), //id
                        cursor.getString(1), //name
                        cursor.getInt(2) //color
                );
                subjectList.add(subject);
            }while(cursor.moveToNext());
        }
        db.close();
        return subjectList;
    }

    public void update(Subject subject) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValue = new ContentValues();
        contentValue.put("name", subject.getName());
        contentValue.put("color",subject.getColor());

        String id = String.valueOf(subject.getId());

        db.update(TABLE_NAME, contentValue, "id=?", new String[]{id});

        db.close();
    }

    public void delete(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME,"id=?", new String[]{ String.valueOf(id) });
        db.close();
    }


}
