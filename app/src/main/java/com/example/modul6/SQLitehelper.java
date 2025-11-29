package com.example.modul6;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SQLitehelper extends SQLiteOpenHelper {
    public static final String TABLE_NAME ="tab_user" ;
    public static final String COLUMN_EMAIL ="email" ;
    public static final String COLUMN_PASSWORD ="password" ;
    public static final String COLUMN_ID ="id" ;
    public static final String COLUMN_NAME ="name" ;
    public SQLitehelper(Context context) {
        super(context, "db_user", null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        String create_table = "CREATE TABLE IF NOT EXISTS " +
                TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_EMAIL + " VARCHAR, " +
                COLUMN_PASSWORD + " VARCHAR, " +
                COLUMN_NAME + " VAECHAR);" ;
        db.execSQL(create_table);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}