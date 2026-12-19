package com.example.loginpage; // change to your package name

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "docmanager.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "documents";

    public static final int FILTER_ALL = 0;
    public static final int FILTER_FAVORITES = 1;
    public static final int FILTER_TRASH = 2;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, "
                + "type TEXT, "
                + "date TEXT, "
                + "favorite INTEGER DEFAULT 0, "
                + "trashed INTEGER DEFAULT 0)");

        // A few sample documents so the list is not empty on first run
        insertRow(db, "Resume.pdf", "PDF");
        insertRow(db, "Invoice_October.docx", "DOCX");
        insertRow(db, "Project_Report.pdf", "PDF");
        insertRow(db, "Class_Photo.jpg", "JPG");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    private static String today() {
        return new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
    }

    private static void insertRow(SQLiteDatabase db, String name, String type) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("type", type);
        values.put("date", today());
        db.insert(TABLE, null, values);
    }

    public long addDocument(String name, String type) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("type", type);
        values.put("date", today());
        return getWritableDatabase().insert(TABLE, null, values);
    }

    public List<Document> getDocuments(int filter) {
        String selection;
        if (filter == FILTER_FAVORITES) {
            selection = "favorite = 1 AND trashed = 0";
        } else if (filter == FILTER_TRASH) {
            selection = "trashed = 1";
        } else {
            selection = "trashed = 0";
        }

        List<Document> list = new ArrayList<>();
        Cursor cursor = getReadableDatabase().query(TABLE, null, selection, null,
                null, null, "id DESC");
        while (cursor.moveToNext()) {
            list.add(new Document(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("type")),
                    cursor.getString(cursor.getColumnIndexOrThrow("date")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("favorite")) == 1,
                    cursor.getInt(cursor.getColumnIndexOrThrow("trashed")) == 1));
        }
        cursor.close();
        return list;
    }

    public void renameDocument(int id, String newName) {
        ContentValues values = new ContentValues();
        values.put("name", newName);
        getWritableDatabase().update(TABLE, values, "id = ?", new String[]{String.valueOf(id)});
    }

    public void setFavorite(int id, boolean favorite) {
        ContentValues values = new ContentValues();
        values.put("favorite", favorite ? 1 : 0);
        getWritableDatabase().update(TABLE, values, "id = ?", new String[]{String.valueOf(id)});
    }

    public void setTrashed(int id, boolean trashed) {
        ContentValues values = new ContentValues();
        values.put("trashed", trashed ? 1 : 0);
        getWritableDatabase().update(TABLE, values, "id = ?", new String[]{String.valueOf(id)});
    }

    public void deleteDocument(int id) {
        getWritableDatabase().delete(TABLE, "id = ?", new String[]{String.valueOf(id)});
    }
}