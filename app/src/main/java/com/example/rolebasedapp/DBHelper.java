package com.example.rolebasedapp;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context c) {
        super(c, "AppDB", null, 1);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY, username TEXT, password TEXT, role TEXT)");
        db.execSQL("CREATE TABLE items(id INTEGER PRIMARY KEY, title TEXT)");
    }

    public void onUpgrade(SQLiteDatabase db, int o, int n) {}

    public void insertUser(String u, String p, String r) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", u);
        cv.put("password", p);
        cv.put("role", r);
        db.insert("users", null, cv);
    }

    public String checkLogin(String u, String p) {
        SQLiteDatabase db = getReadableDatabase();
        @SuppressLint("Recycle") Cursor c = db.rawQuery(
                "SELECT role FROM users WHERE username=? AND password=?",
                new String[]{u, p}
        );
        if (c.moveToFirst())
            return c.getString(0);
        return null;
    }
}

