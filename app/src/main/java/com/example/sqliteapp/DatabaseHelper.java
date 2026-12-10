package com.example.sqliteapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "Student.db", null, 1);
    }

    // Runs only once, to create the table
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE student_table (ID INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, SURNAME TEXT, MARKS INTEGER)");
    }

    // Runs when the database version changes
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS student_table");
        onCreate(db);
    }

    // CREATE
    public boolean insertData(String name, String surname, String marks) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("NAME", name);
        values.put("SURNAME", surname);
        values.put("MARKS", marks);
        long result = db.insert("student_table", null, values);
        return result != -1;
    }

    // READ
    public Cursor getAllData() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM student_table", null);
    }

    // UPDATE
    public boolean updateData(String id, String name, String surname, String marks) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("NAME", name);
        values.put("SURNAME", surname);
        values.put("MARKS", marks);
        int rows = db.update("student_table", values, "ID = ?", new String[]{id});
        return rows > 0;
    }

    // DELETE
    public boolean deleteData(String id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete("student_table", "ID = ?", new String[]{id});
        return rows > 0;
    }
}
